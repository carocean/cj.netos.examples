# ECM Examples changelog

## v1.0.1

- Resolve the case-sensitive Java-to-JSS Hello World reference and add a
  reproducible local invocation.
- Require separate injected credentials for optional HTTPS publishing; the
  examples do not carry a default publication credential.
- Stage only the freshly built runtime chip and check the starter's loaded
  path, digest, and real Java-to-JSS result. Do not treat source or Javadoc
  archives, or files from older builds, as runtime chips.
- Tested scope: Java 8 / Gradle 6.9.4 targeted Hello World; no full-suite,
  package publication or deployed-service validation.
