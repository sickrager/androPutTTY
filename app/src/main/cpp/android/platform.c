/*
 * android/platform.c: Android implementation of the platform seams
 * declared in android/platform.h (derived from the Unix layer).
 *
 * modalfatalbox: on desktop PuTTY this opens a fatal error dialog.
 * The headless Android core has no dialog; log to logcat and abort.
 * Signature follows the declaration in putty.h (NORETURN, const char *).
 */
#include <stdarg.h>
#include <stdio.h>
#include <stdlib.h>

#include <time.h>
#include <android/log.h>

#include "putty.h"

#define LOG_TAG "androPutTY-core"

void modalfatalbox(const char *fmt, ...)
{
    va_list ap;
    va_start(ap, fmt);
    __android_log_vprint(ANDROID_LOG_FATAL, LOG_TAG, fmt, ap);
    va_end(ap);

    va_start(ap, fmt);
    vfprintf(stderr, fmt, ap);
    fputc('\n', stderr);
    va_end(ap);

    abort();
}
unsigned long getticks(void)
{
    struct timespec ts;
    clock_gettime(CLOCK_MONOTONIC, &ts);
    return (unsigned long)((unsigned long long)ts.tv_sec * 1000 +
                           ts.tv_nsec / 1000000);
}

void timer_change_notify(unsigned long next)
{
    (void)next;
}
