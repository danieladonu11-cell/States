
package com.cursokotlin.blue_app.ui.screen.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cursokotlin.blue_app.data.local.PetEntity
import com.cursokotlin.blue_app.ui.components.PetCard
import com.cursokotlin.blue_app.ui.screen.pet.CreatePetScreen
import com.cursokotlin.blue_app.ui.screen.pet.EditPetScreen
import com.cursokotlin.blue_app.ui.screen.pet.PetDetailsScreen
import com.cursokotlin.blue_app.viewmodel.PetViewModel

@Composable
fun MainScreen(petViewModel: PetViewModel) {

    val pets by petViewModel.pets.collectAsState()

    var showCreateForm by remember { mutableStateOf(false) }
    var selectedPet by remember { mutableStateOf<PetEntity?>(null) }
    var petToEdit by remember { mutableStateOf<PetEntity?>(null) }
    var petToDelete by remember { mutableStateOf<PetEntity?>(null) }

    val currentPet = pets.find { it.id == selectedPet?.id }

    if (currentPet != null) {

        PetDetailsScreen(
            pet = currentPet,
            onBack = { selectedPet = null },
            onFeed = { petViewModel.feedPet(currentPet) },
            onPlay = { petViewModel.playWithPet(currentPet) },
            onBath = { petViewModel.bathPet(currentPet) },
            onSleep = { petViewModel.sleepPet(currentPet) }
        )

    } else {

        Scaffold(
            containerColor = Color(0xFFF5F9FE),
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showCreateForm = true },
                    containerColor = Color(0xFF91C7E8),
                    contentColor = Color.White,
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text(
                        text = "+",
                        fontSize = 30.sp
                    )
                }
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 18.dp)
            ) {

                Spacer(modifier = Modifier.height(20.dp))

                // Encabezado
                Text(
                    text = "BLUE PET 🐾",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF83AFCF)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "¡Hola, cuidador!",
                    fontSize = 29.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF365B7D)
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Tus pequeños compañeros te esperan.",
                    fontSize = 14.sp,
                    color = Color(0xFF7893A9)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Tarjeta de resumen
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFDCEFFD)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = "Mis mascotas",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF365B7D)
                            )

                            Text(
                                text = "Cuida de cada una de ellas",
                                fontSize = 12.sp,
                                color = Color(0xFF6485A0)
                            )

                            Text(
                                text = "${pets.size} mascota(s) registradas",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF527C9C)
                            )
                        }

                        Text(
                            text = "🐶 🐱",
                            fontSize = 36.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Título de lista
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Mis compañeros",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF365B7D)
                    )

                    Text(
                        text = "${pets.size} en total",
                        fontSize = 12.sp,
                        color = Color(0xFF83AFCF)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (pets.isEmpty()) {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            Text(
                                text = "🐾",
                                fontSize = 55.sp
                            )

                            Text(
                                text = "¡Tu aventura comienza aquí!",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF365B7D)
                            )

                            Text(
                                text = "Agrega tu primera mascota y comienza a cuidarla.",
                                fontSize = 14.sp,
                                color = Color(0xFF7893A9)
                            )

                            TextButton(
                                onClick = { showCreateForm = true }
                            ) {
                                Text("Agregar mascota")
                            }
                        }
                    }

                } else {

                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        items(
                            items = pets,
                            key = { it.id }
                        ) { pet ->

                            PetCard(
                                pet = pet,
                                onCare = { selectedPet = pet },
                                onEdit = { petToEdit = pet },
                                onDelete = { petToDelete = pet }
                            )
                        }

                        item {
                            Spacer(modifier = Modifier.height(80.dp))
                        }
                    }
                }
            }
        }
    }

    // Registrar mascota
    if (showCreateForm) {
        CreatePetScreen(
            onDismiss = { showCreateForm = false },
            onSave = { newPet ->
                petViewModel.insertPet(newPet)
                showCreateForm = false
            }
        )
    }

    // Editar mascota
    petToEdit?.let { pet ->

        EditPetScreen(
            pet = pet,
            onDismiss = { petToEdit = null },
            onSave = { updatedPet ->
                petViewModel.updatePet(updatedPet)
                petToEdit = null
            }
        )
    }

    // Eliminar mascota
    petToDelete?.let { pet ->

        AlertDialog(
            onDismissRequest = { petToDelete = null },
            containerColor = Color(0xFFF5F9FE),
            title = {
                Text(
                    "Eliminar mascota",
                    color = Color(0xFF365B7D)
                )
            },
            text = {
                Text("¿Estás seguro de que deseas eliminar a ${pet.name}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        petViewModel.deletePet(pet)
                        petToDelete = null
                    }
                ) {
                    Text(
                        "Eliminar",
                        color = Color(0xFFD47785)
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { petToDelete = null }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}
