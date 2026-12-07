
package com.cursokotlin.blue_app.ui.screen.pet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cursokotlin.blue_app.data.local.PetEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetDetailsScreen(
    pet: PetEntity,
    onBack: () -> Unit,
    onFeed: () -> Unit,
    onPlay: () -> Unit,
    onBath: () -> Unit,
    onSleep: () -> Unit
) {

    Scaffold(
        containerColor = Color(0xFFF5F9FE),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Mi mascota 🐾",
                        color = Color(0xFF365B7D),
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    OutlinedButton(
                        onClick = onBack,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("← Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE5F2FC)
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 18.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .size(145.dp)
                    .background(
                        Color(0xFFDCEFFD),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (pet.species.equals("Gato", true)) "🐱" else "🐶",
                    fontSize = 85.sp
                )
            }

            Text(
                text = pet.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF365B7D)
            )

            Text(
                text = "${pet.species} • ${pet.age} años",
                fontSize = 16.sp,
                color = Color(0xFF7893A9)
            )

            Text(
                text = "¡Cuida, juega y comparte momentos!",
                color = Color(0xFF7893A9),
                fontSize = 14.sp
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {

                    Text(
                        text = "💗 Estado de mi mascota",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF365B7D)
                    )

                    PetStatusBar(
                        "🍎 Hambre",
                        pet.hunger,
                        Color(0xFFE9B66F)
                    )

                    PetStatusBar(
                        "💗 Felicidad",
                        pet.happiness,
                        Color(0xFFE99CB9)
                    )

                    PetStatusBar(
                        "⚡ Energía",
                        pet.energy,
                        Color(0xFFE9D078)
                    )

                    PetStatusBar(
                        "🛁 Higiene",
                        pet.hygiene,
                        Color(0xFF83BEDF)
                    )
                }
            }

            Text(
                text = "¿Qué quieres hacer?",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF365B7D)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onFeed,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFE4B8),
                        contentColor = Color(0xFF79572B)
                    )
                ) {
                    Text("🍎 Alimentar")
                }

                Button(
                    onClick = onPlay,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF9DCE9),
                        contentColor = Color(0xFF874D6A)
                    )
                ) {
                    Text("⚽ Jugar")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onBath,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD8EFFB),
                        contentColor = Color(0xFF365B7D)
                    )
                ) {
                    Text("🛁 Bañar")
                }

                Button(
                    onClick = onSleep,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE5DDFC),
                        contentColor = Color(0xFF62528A)
                    )
                ) {
                    Text("🌙 Dormir")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun PetStatusBar(
    title: String,
    value: Int,
    barColor: Color
) {

    val safeValue = value.coerceIn(0, 100)

    Column(
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF526F87)
            )

            Text(
                text = "$safeValue%",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF526F87)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(13.dp)
                .background(
                    Color(0xFFEDF1F5),
                    RoundedCornerShape(20.dp)
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(safeValue / 100f)
                    .height(13.dp)
                    .background(
                        barColor,
                        RoundedCornerShape(20.dp)
                    )
            )
        }
    }
}