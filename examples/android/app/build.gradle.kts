plugins {
    id("com.android.application")
    // id("org.jetbrains.kotlin.android") // descomente se usar Kotlin
}

android {
    namespace = "com.example.java17demo"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.java17demo"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        // VERSION_17 é a escolha recomendada e segura para a maioria dos apps Android
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Se usar Kotlin:
    // kotlinOptions {
    //     jvmTarget = "17"
    // }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

// Toolchain (recomendado) — o Gradle usa/baixa um JDK 17 automaticamente
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

dependencies {
    // Adicione suas dependências aqui
}
