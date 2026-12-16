/*
 * JNI bridge stub for the androPutTTY native core.
 *
 * Placeholder until the upstream PuTTY sources are vendored in.
 * Returns a fixed version marker so the Kotlin side can verify
 * that the native library loads and binds correctly.
 */
#include <jni.h>
#include <string.h>

JNIEXPORT jstring JNICALL
Java_at_freitag_androputty_PuTTYBridge_coreVersion(JNIEnv *env, jobject thiz) {
    (void)thiz;
    return (*env)->NewStringUTF(env, "stub-0.1.0");
}
