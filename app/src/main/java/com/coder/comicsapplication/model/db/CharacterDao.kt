package com.coder.comicsapplication.model.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.coder.comicsapplication.model.db.Constants.CHARACTER_TABLE
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT * FROM $CHARACTER_TABLE ORDER BY id ASC")
    fun getCharacters(): Flow<List<DBCharacter>>

    @Query("SELECT * FROM $CHARACTER_TABLE WHERE id = :photoId")
    fun getCharacters(photoId: Int): Flow<DBCharacter>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun addCharacter(character: DBCharacter)

    @Update
    fun updateCharacter(character: DBCharacter)

    @Delete
    fun deleteCharacter(character: DBCharacter)
}