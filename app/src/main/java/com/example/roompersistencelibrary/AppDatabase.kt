package com.example.roompersistencelibrary

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Daftar semua entity (tabel) dimasukkan di sini
@Database(entities = [Student::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    // Daftarkan DAO yang sudah kita buat tadi
    abstract fun studentDao(): StudentDao

    companion object {
        // Volatile artinya variabel ini bisa segera terlihat oleh thread lain
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // Cek apakah database sudah ada? Jika belum, buat baru.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database" // Nama file database di HP nanti
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}