package at.freitag.androputty

/**
 * JNI bridge to the native PuTTY core (C).
 *
 * The PuTTY core stays in C for the first implementation and is compiled
 * as a native library via the NDK. Every future Kotlin migration step will
 * replace single bridge methods module by module (strangler-fig pattern).
 */
object PuTTYBridge {
    init {
        System.loadLibrary("putty_core")
    }

    /** Returns the version string of the compiled PuTTY core. */
    external fun coreVersion(): String

    /**
     * First real upstream function: wildcard match (utils/wildcard.c).
     * Syntax: * and ? placeholders, [abc]/[a-f] character classes,
     * backslash escapes.
     */
    external fun wcMatch(pattern: String, text: String): Boolean
}
