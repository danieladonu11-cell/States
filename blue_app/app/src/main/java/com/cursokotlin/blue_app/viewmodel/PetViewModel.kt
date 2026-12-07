
package com.cursokotlin.blue_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cursokotlin.blue_app.data.local.PetEntity
import com.cursokotlin.blue_app.data.repository.PetRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PetViewModel(
    private val repository: PetRepository
) : ViewModel() {

    private val _pets = MutableStateFlow<List<PetEntity>>(emptyList())
    val pets: StateFlow<List<PetEntity>> = _pets.asStateFlow()

    init {
        viewModelScope.launch {
            repository.allPets.collect { petList ->
                _pets.value = petList
            }
        }
    }

    // Registrar mascota
    fun insertPet(pet: PetEntity) {
        viewModelScope.launch {
            repository.insertPet(pet)
        }
    }

    // Actualizar mascota
    fun updatePet(pet: PetEntity) {
        viewModelScope.launch {
            repository.updatePet(pet)
        }
    }

    // Eliminar mascota
    fun deletePet(pet: PetEntity) {
        viewModelScope.launch {
            repository.deletePet(pet)
        }
    }

    // Alimentar mascota
    fun feedPet(pet: PetEntity) {
        updatePet(
            pet.copy(
                hunger = (pet.hunger - 20).coerceAtLeast(0),
                happiness = (pet.happiness + 5).coerceAtMost(100)
            )
        )
    }

    // Jugar con mascota
    fun playWithPet(pet: PetEntity) {
        updatePet(
            pet.copy(
                happiness = (pet.happiness + 20).coerceAtMost(100),
                energy = (pet.energy - 15).coerceAtLeast(0)
            )
        )
    }

    // Bañar mascota
    fun bathPet(pet: PetEntity) {
        updatePet(
            pet.copy(
                hygiene = (pet.hygiene + 25).coerceAtMost(100)
            )
        )
    }

    // Hacer dormir a la mascota
    fun sleepPet(pet: PetEntity) {
        updatePet(
            pet.copy(
                energy = (pet.energy + 25).coerceAtMost(100)
            )
        )
    }
}