package at.freitag.androputty

/**
 * JNI bridge to the native PuTTY core (C).
 *
 * The PuTTY core stays in C for the first implementation and is compiled
 * as a native library via the NDK. Every future Kotlin migration step will
 * replace single bridge methods module by module (strangler-fig pattern).
 *
 * Note: coreVersion reports the upstream PuTTY release of the vendored
 * core purely for information. The app's own versioning follows
 * docs/versioning.md and is independent of it.
 */
object PuTTYBridge {
    init {
        System.loadLibrary("putty_core")
    }

    /** Upstream PuTTY release and vendored commit of the compiled core. */
    external fun coreVersion(): String

    /**
     * Upstream wildcard match (utils/wildcard.c).
     * Syntax: * and ? placeholders, [abc]/[a-f] character classes,
     * backslash escapes.
     */
    external fun wcMatch(pattern: String, text: String): Boolean

    /** Selftest of upstream utils modules (tree234 + memory). */
    external fun utilsSelftest(): Boolean
}
