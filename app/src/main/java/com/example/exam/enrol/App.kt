package com.example.exam.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("candidate-enrol-booth", "engine ready=$ok ($message)") }
    }
}
