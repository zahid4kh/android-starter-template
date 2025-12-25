package app.template

import android.app.Application
import app.template.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class TemplateApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin{
            androidContext(this@TemplateApplication)
            modules(appModule)
        }
    }
}