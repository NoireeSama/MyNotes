package com.example.mynotes

import android.view.View
import androidx.recyclerview.widget.RecyclerView

interface OnItemClickListener {
    fun onItemClick(note: Note)
}

class NoteAdapter (
    val notes: List<Note>
    val listener: HomeFragment
): RecyclerView.Adapter<NoteAdapter.NoteViewHolder>(){
    inner class NoteViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        fun  bind(note: Note){
            itemView.setOnClickListener {
                listener.onItemClick(note)
            }
        }
    }
}
