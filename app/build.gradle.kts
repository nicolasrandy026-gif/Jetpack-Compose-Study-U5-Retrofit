plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.plugin.serialization")version "2.1.0"
}

android {
    namespace = "com.jetpackcomposeexecise.myamphibians"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.jetpackcomposeexecise.myamphibians"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // 必须添加这个依赖才能在 Compose 中使用 viewModel()
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")

    //Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0") //Retrofit 的核心库
    implementation("com.squareup.okhttp3:okhttp:4.11.0") //OkHttp，是 Retrofit 的底层“引擎”

    //序列化库
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0") //Kotlin序列化库
    implementation("com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter:1.0.0")//Retrofit与序列化库之间的“翻译官”
    //implementation("com.jakewharton.retrofit:retrofit:2.9.0") //Retrofit 的核心库

    //图片加载库
    implementation("io.coil-kt:coil-compose:2.4.0") //专为 Kotlin 和 Compose 优化的图片加载库

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}