// DELETED the plugins block from here to fix the version conflict

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // If you already added 'com.google.gms.google-services' to settings.gradle.kts, 
        // this block is optional, but keeping it is fine.
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// This block manages the build directory location
val newBuildDir: Directory = rootProject.layout.buildDirectory.dir("../../build").get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
}

subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}