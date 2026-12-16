# Development Rules (adopted from the NativeWebApp project)

This project follows a set of working rules proven in the maintainer's other
Android project. They are binding for all automated contributions.

## Workflow

1. Every change gets a German issue first, then a branch, then a pull request.
2. CI must be green before anything is merged. Failed builds never release.
3. Fix-forward: a failed build is fixed with a follow-up commit, without
   version bumps or revert churn.
4. Device feedback: the maintainer reports errors from the phone only
   (relevant log lines from "What went wrong"). No adb, no local PC.

## Autonomy model (approval levels)

- A1 low risk (docs, CI/workflow, pure test changes, strings, small
  dependency updates): merge autonomously after green CI.
- A2 production code with hermetic (JVM-only, no network) test coverage:
  merge autonomously only when covered by a standing batch pre-approval;
  otherwise require explicit approval.
- A3 device-testing required (UI behavior, runtime risk, theme changes):
  prepare PR plus a device-verification checklist, never merge autonomously.
- A4 strategic (versioning policy, major dependency jumps, distribution):
  one explicit maintainer decision per topic.

## Pre-push checks (binding before every push)

1. Compatibility triple-check: code matches the SDK setup
   (compileSdk/minSdk/targetSdk), matches the exact library versions in
   use, and matches project conventions (namespace, source sets, build
   mechanics). Document version-specific evidence in the PR description.
2. Dependency versions must be verified against official release pages
   before committing them into the version catalog. Never guess versions.
3. Kotlin/escape check of pushed content (regex backslashes, no invalid
   escape sequences); mentally compile against the Kotlin type system
   (byte literals, receiver types, const val compile-time constants,
   single companion object per class).
4. Verify every push_files path against the expected tree, especially
   gradle files (root build file vs app/build file are distinct files).
5. Never push binary files through the API connector (UTF-8/base64
   double-encoding corrupts them); generate binaries in CI instead.

## CI and runner environment

- Transient runner/Maven failures (e.g. HTTP 429, SDK components): treat as
  transient on first occurrence, rerun; only after a second reproducible
  occurrence add an explicit ensure-step to the workflow (sdkmanager).
- Runner images do not provide pinned SDK/NDK/CMake versions reliably;
  prefer defaults and licenses acceptance over hard pins.
- CI compiles only: runtime errors appear on the device. Every A3 PR carries
  a device-verification checklist.

## Repo hygiene

- Cross-cutting renames require a token inventory across ALL layers first:
  code, tests, manifests, build files, resources, generated code.
- Never delete apparently unused resources without searching manifests and
  code for references.
- Sequential git operations only; no parallel commits racing on the same
  branch ("Update is not a fast forward").
- After a merge, verify the tree via the merge commit's file list, not via
  cached file reads.
- German-language repo content is written with real umlauts (ä ö ü ß).
