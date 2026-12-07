
package com.cursokotlin.blue_app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pets")
data class PetEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val species: String,
    val age: Int,
    val description: String = "",

    val hunger: Int = 100,
    val happiness: Int = 100,
    val energy: Int = 100,
    val hygiene: Int = 100
)