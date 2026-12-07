package com.cursokotlin.blue_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.cursokotlin.blue_app.data.local.PetDatabase
import com.cursokotlin.blue_app.data.repository.PetRepository
import com.cursokotlin.blue_app.ui.screen.main.MainScreen
import com.cursokotlin.blue_app.ui.theme.Blue_appTheme
import com.cursokotlin.blue_app.viewmodel.PetViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Crear la base de datos
        val database = Room.databaseBuilder(
            applicationContext,
            PetDatabase::class.java,
            "blue_pet_database"
        ).build()

        // Crear el repositorio
        val repository = PetRepository(database.petDao())

        // Crear el ViewModel
        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(
                modelClass: Class<T>
            ): T {
                if (modelClass.isAssignableFrom(PetViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return PetViewModel(repository) as T
                }
                throw IllegalArgumentException("ViewModel desconocido")
            }
        }

        val petViewModel = ViewModelProvider(
            this,
            factory
        )[PetViewModel::class.java]

        setContent {
            Blue_appTheme {
                MainScreen(
                    petViewModel = petViewModel
                )
            }
        }
    }
}
