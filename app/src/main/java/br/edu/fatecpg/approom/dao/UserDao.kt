package br.edu.fatecpg.approom.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import br.edu.fatecpg.approom.model.User

@Dao
interface UserDao {

    @Query("SELECT * FROM user")
    fun getAll():List<User>
    @Insert
    suspend fun insertAll(vararg user: User)
    @Delete
    suspend fun delete(vararg user: User)
}