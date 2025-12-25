package app.template.ui.screens.main

import androidx.lifecycle.ViewModel
import app.template.data.dao.UserDao
import app.template.data.entity.User

class MainScreenViewModel(
    private val userDao: UserDao
): ViewModel() {
    private suspend fun getUser(): User? {
        return userDao.getUser()
    }
}