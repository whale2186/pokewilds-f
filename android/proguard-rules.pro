-dontobfuscate
-dontoptimize

-keepattributes *Annotation*
-keepattributes Signature
-keepattributes InnerClasses
-keepattributes EnclosingMethod

-keep class com.badlogic.gdx.** { *; }
-keep enum com.badlogic.gdx.** { *; }
-keep class com.esotericsoftware.** { *; }
-keep class com.pkmngen.** { *; }
-keep enum com.pkmngen.** { *; }
-keep class com.google.gson.** { *; }
-keep class org.zeroturnaround.zip.** { *; }
-keep class net.harawata.appdirs.** { *; }

-dontwarn java.awt.**
-dontwarn javax.swing.**
-dontwarn javax.sound.**
-dontwarn oshi.**
-dontwarn shark.**
-dontwarn org.lwjgl.**
-dontwarn gme.**
