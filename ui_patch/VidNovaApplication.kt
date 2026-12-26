package com.vidnova.app

import android.app.Application
import java.io.File

class VidNovaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // অ্যাপ চালু হওয়ার সময় ডিফল্ট ডাউনলোড ফোল্ডার নিশ্চিত করা
        val defaultDir = File(getExternalFilesDir(null) ?: filesDir, "Downloads")
        if (!defaultDir.exists()) {
            defaultDir.mkdirs()
        }
    }
}
