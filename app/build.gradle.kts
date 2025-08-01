plugins {
    id("kotlin-kapt")
    alias(libs.plugins.dagger.hilt)
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.unit_testing"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.unit_testing"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "com.unit_testing.CustomRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)

    //room
    implementation(libs.room.db)
    kapt(libs.roomKapt)

    testImplementation(libs.room.db.testing)
    androidTestImplementation(libs.room.db.testing)
    //mockito
    testImplementation(libs.mockito.core)
    testImplementation(libs.mockito.kotlin)
    // coroutines testing
    testImplementation(libs.coroutines.testing)
    // mock web server
    testImplementation(libs.mockWebServer)

    //retrofit
    implementation (libs.retrofitLibrary)
    implementation (libs.gsonConverter)

    //hilt
    implementation(libs.hiltLibrary)
    kapt(libs.hiltKapt)



    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    testImplementation(libs.test.runner)

    androidTestImplementation(libs.arch.testing)


    androidTestImplementation(libs.test.runner)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.test.core)


    androidTestImplementation(libs.hilt.testing)
    kaptAndroidTest(libs.hiltKapt)
    androidTestAnnotationProcessor(libs.hiltKapt)

    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}