plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.appbanhang"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.appbanhang"
        minSdk = 31
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    packaging {
        resources {
            excludes += "META-INF/DEPENDENCIES"
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.firebase.auth)
    implementation(libs.credentials)
    implementation(libs.credentials.play.services.auth)
    implementation(libs.googleid)
    implementation(libs.firebase.messaging)
    implementation(fileTree(mapOf(
        "dir" to "E:\\zalopay",
        "include" to listOf("*.aar", "*.jar"),
    )))
    implementation(libs.firebase.firestore)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    //glider( ảnh)
    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")
    //lay du lieu
    //RxJava
    implementation ("io.reactivex.rxjava3:rxandroid:3.0.0")
    implementation ("io.reactivex.rxjava3:rxjava:3.0.0")
    // Retrofit
    implementation ("com.squareup.retrofit2:retrofit:2.9.0")
    implementation ("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation ("com.github.akarnokd:rxjava3-retrofit-adapter:3.0.0")
    //bradge
    implementation ("com.nex3z:notification-badge:1.0.4")
    //event bus
    implementation("org.greenrobot:eventbus:3.3.1")
    // paper
    implementation ("io.github.pilgr:paperdb:2.7.2")
    //gson
    implementation ("com.google.code.gson:gson:2.13.1")
    //lottie
    implementation ("com.airbnb.android:lottie:6.6.6")

    implementation ("com.google.auth:google-auth-library-oauth2-http:1.19.0")
    //zalopay
    implementation("com.squareup.okhttp3:okhttp:4.6.0")
    implementation("commons-codec:commons-codec:1.14")
    // youtube
    implementation ("com.pierfrancescosoffritti.androidyoutubeplayer:chromecast-sender:0.30")
    //sliderimage
    implementation("com.github.denzcoskun:ImageSlideshow:0.1.2")

}