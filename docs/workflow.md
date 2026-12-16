# Development workflow without a local PC

This project is developed entirely from a phone, using GitHub and GitHub Actions:

1. Code changes are pushed to the repository (by the maintainer's assistant via the GitHub API).
2. The `android-build` workflow builds the debug APK in the cloud on every push.
3. The APK can be downloaded from the workflow run's artifacts:
   Actions -> Android Build -> latest run -> Artifacts -> androPutTTY-debug-APK
4. The artifact zip contains the APK, which can be installed directly on the phone (unknown sources must be allowed).

Because there is no local Gradle wrapper, the workflow installs Gradle 9.2.0 itself via gradle/actions/setup-gradle. Do not commit a wrapper jar; the build relies on the pinned Gradle version in the workflow.
