package app.template.data

import androidx.room.Database
import androidx.room.RoomDatabase
import app.template.data.dao.UserDao
import app.template.data.entity.User

@Database(
    entities = [User::class],
    version = 1
)
abstract class Database: RoomDatabase() {
    abstract val userDao: UserDao
}