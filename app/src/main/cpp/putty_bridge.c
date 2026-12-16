/*
 * JNI bridge between Kotlin and the native PuTTY core (C).
 *
 * coreVersion: real upstream release (from the generated version.h,
 *              defined by utils/version.c) plus the vendored commit.
 * wcMatch:     upstream wildcard matcher (utils/wildcard.c).
 * utilsSelftest: exercises tree234 + memory from utils/.
 */
#include <jni.h>
#include <stdio.h>
#include <string.h>

#include "putty.h"
#include "tree234.h"

extern const char ver[];

JNIEXPORT jstring JNICALL
Java_at_freitag_androputty_PuTTYBridge_coreVersion(JNIEnv *env, jobject thiz) {
    (void)thiz;
    char buf[128];
    snprintf(buf, sizeof(buf), "%s (upstream %s)", ver, PUTTY_UPSTREAM_COMMIT);
    return (*env)->NewStringUTF(env, buf);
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

static int intcmp(void *av, void *bv)
{
    int a = *(int *)av, b = *(int *)bv;
    return a < b ? -1 : (a > b ? +1 : 0);
}

JNIEXPORT jboolean JNICALL
Java_at_freitag_androputty_PuTTYBridge_utilsSelftest(JNIEnv *env, jobject thiz) {
    (void)env; (void)thiz;
    tree234 *t = newtree234(intcmp);
    if (t == NULL)
        return JNI_FALSE;
    int vals[5] = { 5, 1, 9, 3, 7 };
    for (int i = 0; i < 5; i++) {
        if (add234(t, &vals[i]) == NULL) {
            freetree234(t);
            return JNI_FALSE;
        }
    }
    int needle = 3;
    int *found = find234(t, &needle, NULL);
    jboolean ok = (found == &vals[3]) ? JNI_TRUE : JNI_FALSE;
    freetree234(t);
    return ok;
}
