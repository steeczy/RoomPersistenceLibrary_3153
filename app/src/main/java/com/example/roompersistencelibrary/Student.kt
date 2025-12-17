package com.example.roompersistencelibrary

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_table") // Nama tabel di database nanti
data class Student(
    @PrimaryKey(autoGenerate = true) // ID akan otomatis bertambah (1, 2, 3...)
    val id: Int = 0,
    val nama: String,
    val nim: String
)