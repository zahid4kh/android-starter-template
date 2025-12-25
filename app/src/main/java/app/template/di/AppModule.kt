package app.template.di

import androidx.room.Room
import app.template.data.Database
import app.template.data.dao.UserDao
import app.template.ui.screens.main.MainScreenViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import kotlin.jvm.java
import org.koin.core.module.dsl.viewModel

val appModule = module {
    single<Database> {
        Room.databaseBuilder(
            androidContext(),
            Database::class.java,
            "test.db"
        )
            .fallbackToDestructiveMigration(true).build()
    }

    single<UserDao> { get<Database>().userDao }

    viewModel { MainScreenViewModel(get()) }
}