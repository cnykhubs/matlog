# Project-specific ProGuard/R8 rules.

-dontobfuscate
-optimizations !code/allocation/variable

-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable

# App widget entry point is instantiated by the system.
-keep class com.pluscubed.logcat.RecordingWidgetProvider {*;}
