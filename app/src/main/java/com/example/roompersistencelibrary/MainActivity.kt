package com.example.roompersistencelibrary

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    // Deklarasi variabel
    private lateinit var db: AppDatabase
    private lateinit var studentAdapter: StudentAdapter
    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var btnSave: Button
    private lateinit var recyclerView: RecyclerView

    // Variabel tambahan untuk fitur Edit (Tugas Mandiri)
    private var isEditMode = false
    private var studentToEdit: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inisialisasi View (Sesuai ID di layout)
        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        btnSave = findViewById(R.id.btnSave)
        recyclerView = findViewById(R.id.recyclerView)

        // 2. Inisialisasi Database
        db = AppDatabase.getDatabase(this)

        // 3. Setup RecyclerView
        setupRecyclerView()

        // 4. Load Data saat aplikasi pertama kali dibuka
        loadData()

        // 5. Aksi Tombol Simpan
        btnSave.setOnClickListener {
            saveData()
        }
    }

    private fun setupRecyclerView() {
        // Kita pasang "telinga" (Listener) untuk mendengar klik dari Adapter
        studentAdapter = StudentAdapter(arrayListOf(), object : StudentAdapter.OnAdapterListener {

            // Logika Hapus (Delete)
            override fun onDelete(student: Student) {
                lifecycleScope.launch {
                    db.studentDao().deleteStudent(student)
                    loadData() // Refresh list setelah dihapus
                    Toast.makeText(this@MainActivity, "Data Dihapus", Toast.LENGTH_SHORT).show()
                }
            }

            // Logika Edit (Update) - Menyiapkan form
            override fun onEdit(student: Student) {
                isEditMode = true
                studentToEdit = student

                // Masukkan data lama ke EditText
                etNama.setText(student.nama)
                etNim.setText(student.nim)

                // Ubah teks tombol biar user tahu ini mode edit
                btnSave.text = "Update"
            }
        })

        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = studentAdapter
        }
    }

    private fun loadData() {
        // Mengambil data dari database di background thread
        lifecycleScope.launch {
            val students = db.studentDao().getAllStudents()
            studentAdapter.setData(students)
        }
    }

    private fun saveData() {
        val nama = etNama.text.toString()
        val nim = etNim.text.toString()

        // Validasi: Nama dan NIM tidak boleh kosong
        if (nama.isNotEmpty() && nim.isNotEmpty()) {
            lifecycleScope.launch {
                if (isEditMode && studentToEdit != null) {
                    // --- Logika UPDATE (Edit Data) ---
                    val updatedStudent = Student(
                        id = studentToEdit!!.id, // ID harus sama agar mereplace data lama
                        nama = nama,
                        nim = nim
                    )
                    db.studentDao().updateStudent(updatedStudent)
                    Toast.makeText(this@MainActivity, "Data Berhasil Diupdate", Toast.LENGTH_SHORT).show()

                    // Kembalikan form ke kondisi awal (Reset)
                    resetForm()
                } else {
                    // --- Logika INSERT (Simpan Baru) ---
                    val newStudent = Student(nama = nama, nim = nim)
                    db.studentDao().insertStudent(newStudent)
                    Toast.makeText(this@MainActivity, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show()

                    // Bersihkan input
                    etNama.text.clear()
                    etNim.text.clear()
                }

                // Refresh list agar data terbaru muncul
                loadData()
            }
        } else {
            Toast.makeText(this, "Nama dan NIM wajib diisi!", Toast.LENGTH_SHORT).show()
        }
    }

    // Fungsi helper untuk mereset form setelah edit selesai
    private fun resetForm() {
        etNama.text.clear()
        etNim.text.clear()
        isEditMode = false
        studentToEdit = null
        btnSave.text = "Simpan"
    }
}