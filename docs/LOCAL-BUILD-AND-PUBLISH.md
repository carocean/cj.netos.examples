# Build locally; publish only with explicit configuration

Scope: Examples v1.0.1. The Java 8 / Gradle 6.9.4 build, dependency
coordinates and normal Maven resolution are unchanged. No deployment
credentials are needed to configure ordinary Gradle tasks or to run the Java
to JSS smoke using the exact local ECM 2.4.1 artifacts. This change does not
publish artifacts or test access to a publisher.

The legacy `uploadArchives` task refuses to run unless its own explicit
HTTPS destination and a full credential pair are provided in the process
environment: `ECM_EXAMPLES_PUBLISH_URL`,
`ECM_EXAMPLES_PUBLISH_USER`, and `ECM_EXAMPLES_PUBLISH_PASSWORD`.
Use a trusted local secret manager or CI secret injection; do not place
values in files or command-line arguments. The ordinary resolution repository
is not used as an implicit publication destination. Do not pass credentials
embedded in the URL.

Run the smoke test from the repository root with the four exact local JARs:

```sh
JAVA_HOME=/path/to/jdk8 bash tools/smoke-staged-java-jss.sh \
  /path/to/gradle-6.9.4/bin/gradle \
  /path/to/cj.studio.ecm.corelib-2.4.1.jar /path/to/cj.ultimate-2.4.1.jar \
  /path/to/log4j-1.2.17.jar /path/to/snakeyaml-1.26.jar
```
