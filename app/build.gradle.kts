plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.legacy.kapt)
}

android {
    namespace = "com.swagatmali.cleanmvi"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.swagatmali.cleanmvi"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-DEBUG"
            // Debug/Staging base URL – swap with your own mock or staging script ID
            buildConfigField(
                "String",
                "BASE_URL",
                "\"https://script.google.com/macros/s/AKfycbyGV9u_jFL4kfrytOOp7Q7H-A9npwIb2OT-XzThz_eYWImNoUbOBOEeBVm7rOBG7xlsHQ/\""
            )
            resValue("string", "app_name", "StudentApp Debug")
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            buildConfigField(
                "String",
                "BASE_URL",
                "\"https://script.google.com/macros/s/AKfycbyGV9u_jFL4kfrytOOp7Q7H-A9npwIb2OT-XzThz_eYWImNoUbOBOEeBVm7rOBG7xlsHQ/\""
            )
            resValue("string", "app_name", "StudentApp")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
        resValues = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.bundles.compose)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    implementation(libs.bundles.hilt)
    kapt(libs.hilt.android.compiler)
    implementation(libs.bundles.retrofit)
    implementation(libs.kotlinx.coroutines.android)
}
kapt {
    correctErrorTypes = true
}