package com.alexey.main

import android.app.Application
import com.alexey.main.di.appModule
import com.alexey.main.feature.profile.profileModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(appModule, profileModule)
        }
    }
}
