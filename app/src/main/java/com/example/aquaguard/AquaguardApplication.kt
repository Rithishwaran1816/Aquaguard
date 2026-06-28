package com.example.aquaguard

import android.app.Application
import com.example.aquaguard.di.AppContainer
import com.example.aquaguard.di.AppContainerImpl

class AquaguardApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainerImpl()
    }
}
