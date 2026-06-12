plugins {
    alias(libs.plugins.android.application)
    // ADICIONE ESTA LINHA ABAIXO:
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.imccolculator"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.imccolculator"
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
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // ---- DEPENDÊNCIAS DO FIREBASE ----
    // Importa o Firebase BoM (Bill of Materials) para gerenciar as versões automaticamente
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))

    // Adiciona a biblioteca do Cloud Firestore para o CRUD
    implementation("com.google.firebase:firebase-firestore")
}