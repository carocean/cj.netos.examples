#!/usr/bin/env bash
# Verify the actual Gradle release task and starter with caller-supplied exact JARs.
set -euo pipefail
[[ $# == 5 && -x "${JAVA_HOME:-}/bin/javac" && -x "$1" ]] || {
  echo 'Usage: JAVA_HOME=/path/jdk8 smoke-staged-java-jss.sh GRADLE CORELIB ULTIMATE LOG4J SNAKEYAML' >&2
  exit 2
}
gradle=$(realpath "$1"); shift
version=$("$JAVA_HOME/bin/java" -version 2>&1)
[[ "$version" == *'version "1.8.'* ]] || { echo 'JDK 8 required' >&2; exit 2; }
"$gradle" --version | grep -Fxq 'Gradle 6.9.4'
repo=$(cd "$(dirname "$0")/.." && pwd -P)
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT
mkdir "$work"/{inputs,stage,run}
names=(cj.studio.ecm.corelib-2.4.1.jar cj.ultimate-2.4.1.jar log4j-1.2.17.jar snakeyaml-1.26.jar)
index=0
cp_list=''
for input; do
  [[ -f "$input" && ${input##*/} == "${names[index]}" ]] || {
    echo "Expected exact input basename: ${names[index]}" >&2; exit 2
  }
  target="$work/inputs/${names[index]}"
  cp "$input" "$target"
  cmp -s "$input" "$target"
  cp_list="${cp_list:+$cp_list:}$target"
  ((index+=1))
done
(cd "$work/inputs"; sha256sum "${names[@]}")
# Build from tracked source (including tracked working changes), never a checkout's
# generated build, work, or starter outputs. No legacy Maven access.
cd "$repo"
git ls-files -z | tar --null -T - -cf - | tar -xf - -C "$work/run"
cd "$work/run"
cat > "$work/offline.gradle" <<'GRADLE'
gradle.projectsLoaded {
    allprojects {
        repositories {
            flatDir { dirs System.getenv('ECM_HELLO_LOCAL_INPUTS') }
        }
    }
}
GRADLE
export ECM_HELLO_LOCAL_INPUTS="$work/inputs"
unset ECM_EXAMPLES_PUBLISH_URL ECM_EXAMPLES_PUBLISH_USER ECM_EXAMPLES_PUBLISH_PASSWORD
chip=cj.netos.examples.helloworld.ecm
starter=$chip.starter
mkdir -p "$chip/build/libs"
echo 'stale packaging sentinel' > "$work/sentinel"
"$JAVA_HOME/bin/jar" cf "$chip/build/libs/stale-sentinel.jar" -C "$work" sentinel
"$gradle" --offline --no-daemon --configure-on-demand --max-workers=2 \
  --project-cache-dir "$work/project-cache" -I "$work/offline.gradle" \
  "-PhelloStage=$work/stage" ":$chip:release" ":$starter:classes"
project_version=$(sed -nE 's/^engineer_version=([0-9]+\.[0-9]+\.[0-9]+)$/\1/p' gradle.properties)
[[ $project_version =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]] || { echo 'Invalid or ambiguous engineer_version' >&2; exit 2; }
output="$chip-$project_version.jar"
find "$work/stage" -type f -printf '%f\n' | sort > "$work/stage.list"
[[ $(cat "$work/stage.list") == "$output" ]] || {
    echo 'Gradle did not stage exactly the runtime chip' >&2; exit 1
}
cmp "$chip/build/libs/$output" "$work/stage/$output"
digest=$(sha256sum "$work/stage/$output" | cut -d ' ' -f1)
launcher="$starter/build/classes/java/main"
main=cj.netos.examples.helloworld.ecm.HelloMain
"$JAVA_HOME/bin/java" -cp "$cp_list:$launcher" "$main" "$work/stage/$output" "$digest" > "$work/hello.log" 2>&1 || { cat "$work/hello.log" >&2; exit 1; }
grep -F 'The result of the Java service calling the JSS service: Hello Andrew!!' "$work/hello.log"
grep -Fx "Verified staged chip SHA-256: $digest" "$work/hello.log"
jss=cj/netos/examples/helloworld/ecm/jss/HelloJssService.jss.js
unzip -p "$work/stage/$output" "$jss" > "$work/staged.jss.js"
cmp "$work/staged.jss.js" "$work/stage/work/modules/helloJss/$jss"

printf 'later bytes' >> "$work/stage/$output"
if "$JAVA_HOME/bin/java" -cp "$cp_list:$launcher" "$main" "$work/stage/$output" "$digest" > "$work/stale.log" 2>&1; then
    echo 'Starter unexpectedly accepted mismatching bytes' >&2; exit 1
fi
grep -Fq 'Staged chip digest does not match' "$work/stale.log"
echo 'PASS: exact Gradle-staged chip; altered same-name bytes rejected'
