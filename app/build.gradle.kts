import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "io.github.tufein.duofrost"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "io.github.tufein.duofrost"
        minSdk = 33
        targetSdk = 36
        versionCode = 33
        versionName = "2.6.0-alpha.4"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Release signing is externalized to a gitignored keystore.properties so no
    // credentials live in version control. Whoever has the keystore + properties
    // (e.g. the maintainer's local checkout) produces a signed release; everyone
    // else — including CI and other contributors — builds an unsigned release
    // and signs separately. Falls back gracefully when the file is absent.
    val keystorePropsFile = rootProject.file("keystore.properties")
    val hasReleaseSigning = keystorePropsFile.exists()
    if (hasReleaseSigning) {
        val keystoreProps = Properties()
        keystorePropsFile.inputStream().use { keystoreProps.load(it) }
        signingConfigs {
            create("release") {
                storeFile = rootProject.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (hasReleaseSigning) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }
    testOptions {
        unitTests.isIncludeAndroidResources = true
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// AGP 9 has built-in Kotlin support; kotlinOptions inside android {} no longer applies.
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    testImplementation("org.robolectric:robolectric:4.16.1")
    // Real org.json on the JVM test classpath (Android's is a throwing stub),
    // so plugin-catalogue parsing can be unit-tested.
    testImplementation("org.json:json:20240303")
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
