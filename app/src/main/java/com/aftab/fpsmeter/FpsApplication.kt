package com.aftab.fpsmeter

import android.app.Application
import com.aftab.fpsmeter.crash.CrashHandler

class FpsApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        CrashHandler.install(this)
    }
}
