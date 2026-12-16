# androPutTTY proguard rules
# JNI callbacks into the native bridge must be kept.
-keepclasseswithmembernames class at.freitag.androputty.** {
    native <methods>;
}
