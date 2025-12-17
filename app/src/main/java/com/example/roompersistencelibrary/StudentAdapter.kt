package com.example.roompersistencelibrary

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val studentList: ArrayList<Student>,
    private val listener: OnAdapterListener
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvNim: TextView = itemView.findViewById(R.id.tvNim)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = studentList[position]
        holder.tvNama.text = student.nama
        holder.tvNim.text = student.nim

        // Klik pada item list untuk Edit (Tugas Mandiri)
        holder.itemView.setOnClickListener {
            listener.onEdit(student)
        }

        // Klik pada ikon sampah untuk Hapus (Tugas Mandiri)
        holder.btnDelete.setOnClickListener {
            listener.onDelete(student)
        }
    }

    override fun getItemCount() = studentList.size

    fun setData(list: List<Student>) {
        studentList.clear()
        studentList.addAll(list)
        notifyDataSetChanged()
    }

    // Interface untuk komunikasi ke Activity
    interface OnAdapterListener {
        fun onDelete(student: Student)
        fun onEdit(student: Student)
    }
}