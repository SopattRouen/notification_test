plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

// Apply the Google Services plugin using Kotlin DSL syntax
apply(plugin = "com.google.gms.google-services")

android {
    namespace = "com.example.notification_app"
    compileSdk = flutter.compileSdkVersion
    
    // FIX 1: Explicitly set NDK to version 27
    ndkVersion = "27.0.12077973"

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
        // FIX 2: Enable core library desugaring globally here (This is enough for all build types)
        isCoreLibraryDesugaringEnabled = true
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.notification_app"
        minSdk = 23
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
        // REMOVED the specific 'debug' block to prevent the error.
        // The setting in 'compileOptions' above handles it automatically.
    }
}

flutter {
    source = "../.."
}

dependencies {
    // FIX 3: Add the desugaring dependency
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")
}