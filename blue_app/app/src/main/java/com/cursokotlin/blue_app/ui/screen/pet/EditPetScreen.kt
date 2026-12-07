package com.cursokotlin.blue_app.ui.screen.pet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cursokotlin.blue_app.data.local.PetEntity

@Composable
fun EditPetScreen(
    pet: PetEntity,
    onDismiss: () -> Unit,
    onSave: (PetEntity) -> Unit
) {
    var name by remember(pet.id) {
        mutableStateOf(pet.name)
    }

    var species by remember(pet.id) {
        mutableStateOf(pet.species)
    }

    var age by remember(pet.id) {
        mutableStateOf(pet.age.toString())
    }

    var description by remember(pet.id) {
        mutableStateOf(pet.description)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar mascota 🐾") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Selecciona la especie")

                OutlinedButton(
                    onClick = { species = "Perro" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (species == "Perro") "✓ 🐶 Perro" else "🐶 Perro")
                }

                OutlinedButton(
                    onClick = { species = "Gato" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (species == "Gato") "✓ 🐱 Gato" else "🐱 Gato")
                }

                OutlinedTextField(
                    value = age,
                    onValueChange = {
                        if (it.all { c -> c.isDigit() }) age = it
                    },
                    label = { Text("Edad en años") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Descripción") },
                    modifier = Modifier.fillMaxWidth()
                )

                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsedAge = age.toIntOrNull()

                    when {
                        name.isBlank() ->
                            errorMessage = "Escribe un nombre."

                        parsedAge == null ->
                            errorMessage = "Escribe una edad válida."

                        parsedAge > 100 ->
                            errorMessage = "La edad máxima es 100 años."

                        else -> {
                            onSave(
                                pet.copy(
                                    name = name.trim(),
                                    species = species,
                                    age = parsedAge,
                                    description = description.trim()
                                )
                            )
                        }
                    }
                }
            ) {
                Text("Guardar cambios")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}