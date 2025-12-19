plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-kapt")
}

android {
    namespace = "com.example.jardinpvz"
    compileSdk {
        version = release(36)

        buildFeatures {
            viewBinding = true
        }
    }



    defaultConfig {
        applicationId = "com.example.jardinpvz"
        minSdk = 24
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
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    dependencies {
        // 1. Navegación y UI
        implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
        implementation("androidx.navigation:navigation-ui-ktx:2.7.7")
        implementation("com.google.android.material:material:1.11.0") // Para diseños bonitos
        implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")

        // 2. Retrofit (Para consumir API Externa y tu Backend) - OBLIGATORIO
        implementation("com.squareup.retrofit2:retrofit:2.9.0")
        implementation("com.squareup.retrofit2:converter-gson:2.9.0")
        implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

        // 3. Room (Base de datos Local) - OBLIGATORIO
        val roomVersion = "2.6.1"
        implementation("androidx.room:room-runtime:$roomVersion")
        implementation("androidx.room:room-ktx:$roomVersion")
        kapt("androidx.room:room-compiler:$roomVersion") // Necesitas aplicar plugin 'kotlin-kapt' arriba

        // 4. Corrutinas (Para no bloquear la UI)
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

        // 5. Carga de Imágenes (Para fotos de plantas)
        implementation("com.github.bumptech.glide:glide:4.16.0")

        // 6. Pruebas Unitarias - OBLIGATORIO (80% coverage)
        testImplementation("junit:junit:4.13.2")
        testImplementation("org.mockito:mockito-core:5.11.0")
        testImplementation("org.mockito.kotlin:mockito-kotlin:5.2.1")
    }
}