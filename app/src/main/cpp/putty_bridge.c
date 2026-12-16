/*
 * JNI bridge between Kotlin and the native PuTTY core (C).
 *
 * coreVersion: placeholder until the upstream version metadata is wired up.
 * wcMatch: first real upstream function (utils/wildcard.c).
 */
#include <jni.h>
#include <string.h>

#include "putty.h"

JNIEXPORT jstring JNICALL
Java_at_freitag_androputty_PuTTYBridge_coreVersion(JNIEnv *env, jobject thiz) {
    (void)thiz;
    return (*env)->NewStringUTF(env, "stub-0.0.1");
}

JNIEXPORT jboolean JNICALL
Java_at_freitag_androputty_PuTTYBridge_wcMatch(JNIEnv *env, jobject thiz,
                                               jstring jpattern, jstring jtext) {
    (void)thiz;
    const char *pattern = (*env)->GetStringUTFChars(env, jpattern, NULL);
    const char *text = (*env)->GetStringUTFChars(env, jtext, NULL);
    jboolean result = wc_match(pattern, text) ? JNI_TRUE : JNI_FALSE;
    (*env)->ReleaseStringUTFChars(env, jpattern, pattern);
    (*env)->ReleaseStringUTFChars(env, jtext, text);
    return result;
}
