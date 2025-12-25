package app.template.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import app.template.data.entity.User

@Dao
interface UserDao {
    @Update
    suspend fun updateUser(user: User)

    @Insert
    suspend fun createUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)

    @Query("SELECT * FROM user LIMIT 1")
    suspend fun getUser(): User?
}