package com.coder.comicsapplication.model.db

import kotlinx.coroutines.flow.Flow

class CollectionDbRepoImpl(private val characterDao: CharacterDao) : CollectionDbRepo {
    override suspend fun getCharactersFromRepo(): Flow<List<DBCharacter>> =
        characterDao.getCharacters()

    override suspend fun getCharacterFromRepo(characterId: Int): Flow<DBCharacter> =
        characterDao.getCharacters(characterId)

    override suspend fun addCharacterToRepo(character: DBCharacter) =
        characterDao.addCharacter(character)

    override suspend fun updateCharacterToRepo(character: DBCharacter) =
        characterDao.updateCharacter(character)

    override suspend fun deleteCharacterFromRepo(character: DBCharacter) =
        characterDao.deleteCharacter(character)
}