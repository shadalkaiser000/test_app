
buildscript {
    val kotlinVersion by extra("2.1.21")
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.1.4") // or latest version
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.22") // match your Kotlin version
        classpath("com.google.gms:google-services:4.4.1") // Firebase plugin
    }
}



allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

plugins {
    // Existing plugins (if any)
    id("com.google.gms.google-services") version "4.4.2" apply false
}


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

