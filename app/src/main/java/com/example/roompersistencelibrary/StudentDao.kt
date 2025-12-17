package com.example.roompersistencelibrary

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface StudentDao {
    // Fungsi untuk menambah data (Guided Practice)
    @Insert
    suspend fun insertStudent(student: Student)

    // Fungsi untuk menampilkan semua data urut nama A-Z (Guided Practice)
    @Query("SELECT * FROM student_table ORDER BY nama ASC")
    suspend fun getAllStudents(): List<Student>

    // Fungsi untuk menghapus data (Guided Practice)
    @Delete
    suspend fun deleteStudent(student: Student)

    // Fungsi untuk mengedit data (Tugas Mandiri)
    // Sesuai instruksi "E. Latihan Mandiri" untuk menambahkan fitur Edit
    @Update
    suspend fun updateStudent(student: Student)
}