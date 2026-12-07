
package com.cursokotlin.blue_app.ui.screen.pet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cursokotlin.blue_app.data.local.PetEntity

@Composable
fun CreatePetScreen(
    onDismiss: () -> Unit,
    onSave: (PetEntity) -> Unit
) {
    var name by rememberSaveable { mutableStateOf("") }
    var species by rememberSaveable { mutableStateOf("Perro") }
    var age by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("🐾 Adoptar una mascota")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nombre") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Selecciona una especie")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (species == "Perro") {
                        Button(
                            onClick = { species = "Perro" },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("🐶 Perro")
                        }
                    } else {
                        OutlinedButton(
                            onClick = { species = "Perro" },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("🐶 Perro")
                        }
                    }

                    if (species == "Gato") {
                        Button(
                            onClick = { species = "Gato" },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("🐱 Gato")
                        }
                    } else {
                        OutlinedButton(
                            onClick = { species = "Gato" },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("🐱 Gato")
                        }
                    }
                }

                OutlinedTextField(
                    value = age,
                    onValueChange = {
                        if (it.all { character -> character.isDigit() }) {
                            age = it
                        }
                    },
                    label = { Text("Edad en años") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Descripción") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )

                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = androidx.compose.material3.MaterialTheme
                            .colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsedAge = age.toIntOrNull()

                    when {
                        name.isBlank() -> {
                            errorMessage = "Escribe el nombre de tu mascota."
                        }

                        age.isBlank() || parsedAge == null -> {
                            errorMessage = "Escribe una edad válida."
                        }

                        parsedAge > 100 -> {
                            errorMessage = "La edad debe ser menor o igual a 100."
                        }

                        else -> {
                            val newPet = PetEntity(
                                name = name.trim(),
                                species = species,
                                age = parsedAge,
                                description = description.trim()
                            )

                            onSave(newPet)
                        }
                    }
                }
            ) {
                Text("Registrar")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
