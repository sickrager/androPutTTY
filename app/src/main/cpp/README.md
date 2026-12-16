# Native PuTTY core

This directory holds the C part of androPutTTY.

- `putty_bridge.c`: JNI bridge between Kotlin and the native core.
- Upstream PuTTY sources (https://git.tartarus.org/simon/putty.git) will be
  vendored here and compiled via CMake/NDK once evaluation starts.

The Kotlin side must never call native code outside `PuTTYBridge.kt`;
this single seam is what the later strangler-fig migration to Kotlin
will operate on.
