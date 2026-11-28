
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.citafacil"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.citafacil"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf(
                    "androidx.**",
                    "kotlin.**",
                    "kotlinx.**"
                )
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    // =================================
    // DEPENDENCIAS DE ANDROID
    // =================================

    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation(libs.play.services.maps)

    // =================================
    // COMUNICACIÓN CON EL BACKEND
    // =================================

    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // =================================
    // PRUEBAS UNITARIAS - JUNIT 4
    // =================================

    testImplementation("junit:junit:4.13.2")

    // =================================
    // PRUEBAS INSTRUMENTALES - ANDROID
    // =================================

    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    androidTestImplementation("androidx.test.espresso:espresso-intents:3.6.1")
}
