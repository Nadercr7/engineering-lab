plugins { alias(libs.plugins.android.application) }

android {
    namespace = "com.atefmousa.store_app_2"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.atefmousa.store_app_2"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}
dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.cardview:cardview:1.0.0")
    testImplementation(libs.junit)
}
