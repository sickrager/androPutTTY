# Architecture

## Layers

1. UI / app logic (Kotlin, Jetpack Compose)
2. PuTTYBridge (Kotlin, the only JNI seam)
3. Native PuTTY core (C, compiled via NDK/CMake)

## Rules

- All native access goes through `PuTTYBridge.kt`. No other Kotlin code
  may declare `external fun` or load the native library.
- The Kotlin migration (strangler fig) replaces bridge methods one module
  at a time; the C core remains the reference implementation and is kept
  buildable until the final stage.
- Toolchain: AGP 9.2.0, Gradle 9.2.0, compile/min/target SDK 37 (Android 17).
