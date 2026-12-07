
package com.cursokotlin.blue_app.data.repository

import com.cursokotlin.blue_app.data.local.PetDao
import com.cursokotlin.blue_app.data.local.PetEntity
import kotlinx.coroutines.flow.Flow

class PetRepository(
    private val petDao: PetDao
) {

    val allPets: Flow<List<PetEntity>> =
        petDao.getAllPets()

    fun getPetById(id: Int): Flow<PetEntity?> {
        return petDao.getPetById(id)
    }

    suspend fun insertPet(pet: PetEntity) {
        petDao.insertPet(pet)
    }

    suspend fun updatePet(pet: PetEntity) {
        petDao.updatePet(pet)
    }

    suspend fun deletePet(pet: PetEntity) {
        petDao.deletePet(pet)
    }
}
