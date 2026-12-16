# Versioning policy

- **v0.0.x**: everything until the first working version, i.e. until SSH
  connections (the main goal) work stably. The counter x starts at 1 and is
  incremented by +1 for every successful change, extension or code
  contribution (v0.0.1, v0.0.2, ... v0.0.1298, ...).
- **v0.1.0**: the version where the GUI has been layered over all functions
  that still exist in C and have not yet been translated to Kotlin - in
  other words: PuTTY for Android is built and working.
- **v1.0.0**: when everything works and no C code remains (the completed
  strangler-fig migration to Kotlin).

This policy replaces semantic-versioning habits: while the project is in
the v0.0.x phase there are no minor or major bumps, only the incrementing
patch counter.
