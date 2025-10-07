plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    kotlin("plugin.serialization") version "2.2.0"
}

android {
    namespace = "com.dap.supabase001"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.dap.supabase001"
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
    buildFeatures{
        viewBinding = true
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
    /*
       Supabase: https://supabase.com/docs/guides/getting-started/quickstarts/kotlin
     */
    implementation(platform("io.github.jan-tennert.supabase:bom:3.2.3"))
    implementation("io.github.jan-tennert.supabase:postgrest-kt:3.2.3")
    implementation("io.ktor:ktor-client-android:3.2.3")
    //Storage
    implementation("io.github.jan-tennert.supabase:storage-kt:3.2.4")

    /*
     Fragment
     */
    implementation("androidx.fragment:fragment-ktx:1.8.3")

    /* PICASSO:
         * https://keepcoding.io/blog/que-son-corrutinas-en-kotlin/
         * github:
         * https://github.com/square/picasso
         * */
    implementation ("com.squareup.picasso:picasso:2.8")

}