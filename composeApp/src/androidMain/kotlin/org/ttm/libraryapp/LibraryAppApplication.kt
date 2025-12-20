package org.ttm.libraryapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.ttm.libraryapp.di.initKoin

class LibraryAppApplication : Application(){
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@LibraryAppApplication)
        }
    }
}