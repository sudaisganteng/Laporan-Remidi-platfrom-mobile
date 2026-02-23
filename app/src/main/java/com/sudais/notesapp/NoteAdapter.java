package com.sudais.notesapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sudais.notesapp.data.NoteWithCategory;

import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    private List<NoteWithCategory> notes = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEdit(NoteWithCategory note);
        void onDelete(NoteWithCategory note);
    }

    public NoteAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setNotes(List<NoteWithCategory> notes) {
        this.notes = notes;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, content, category;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            content = itemView.findViewById(R.id.tvContent);
            category = itemView.findViewById(R.id.tvCategory);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);

        ViewHolder holder = new ViewHolder(view);

        view.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                listener.onEdit(notes.get(pos));
            }
        });

        view.setOnLongClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                listener.onDelete(notes.get(pos));
            }
            return true;
        });

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NoteWithCategory note = notes.get(position);

        holder.title.setText(note.title);
        holder.content.setText(note.content);
        holder.category.setText(note.categoryName);
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }
}