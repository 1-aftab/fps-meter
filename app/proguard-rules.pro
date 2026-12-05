# Aggressive Code & Resource Shrinking Rules for FPS Meter

# Repackage all non-kept classes into root package to shrink DEX string pool
-repackageclasses ''
-allowaccessmodification

# Preserve line numbers and source file for accurate crash reporting in CrashActivity
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Preserve standard annotations and generic signatures for Compose and Coroutines
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# Shizuku API & Provider (Binder interfaces, AIDL, and reflection)
-keep class rikka.shizuku.** { *; }
-keep interface rikka.shizuku.** { *; }
-dontwarn rikka.shizuku.**
-keep class dev.rikka.shizuku.** { *; }
-keep interface dev.rikka.shizuku.** { *; }
-dontwarn dev.rikka.shizuku.**

# Android Components & Background Services
-keep class com.aftab.fpsmeter.service.** { *; }
-keep class com.aftab.fpsmeter.overlay.** { *; }
-keep class com.aftab.fpsmeter.accessibility.** { *; }
-keep class com.aftab.fpsmeter.crash.** { *; }

# Models & Settings
-keep class com.aftab.fpsmeter.model.** { *; }
-keepclassmembers class com.aftab.fpsmeter.viewmodel.OverlaySettings** { *; }

# AndroidX Lifecycle & ViewModel
-keep class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}
-keep class * extends androidx.lifecycle.AndroidViewModel {
    <init>(...);
}

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-dontwarn kotlinx.coroutines.**

# Compose
-dontwarn androidx.compose.**