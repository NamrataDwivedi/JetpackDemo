package com.coder.comicsapplication.model.db

import kotlinx.coroutines.flow.Flow

interface CollectionDbRepo {

    suspend fun getCharactersFromRepo() : Flow<List<DBCharacter>>

    suspend fun getCharacterFromRepo(characterId: Int): Flow<DBCharacter>

    suspend fun addCharacterToRepo(character: DBCharacter)

    suspend fun updateCharacterToRepo(character: DBCharacter)

    suspend fun deleteCharacterFromRepo(character: DBCharacter)
}