package com.coder.comicsapplication.model.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.coder.comicsapplication.model.Photos
import com.coder.comicsapplication.model.db.Constants.CHARACTER_TABLE

@Entity(tableName = CHARACTER_TABLE)
data class DBCharacter(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val apiId: Int?,
    val name: String?,
    val thumbnail: String?,
    val description: String?
) {
    companion object {
        fun fromCharacter(character: Photos) =
            DBCharacter(
                id = 0,
                apiId = character.id,
                name = character.title,
                thumbnail = character.url,
                description = character.description
                )
    }
}