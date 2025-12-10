package com.example.campuscompanion.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campuscompanion.R;
import com.example.campuscompanion.data.Note;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    public interface OnNoteLongClick {
        void onDelete(Note note);
    }

    private final OnNoteLongClick onNoteLongClick;
    private final DateFormat dateFormat = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT);
    private List<Note> notes = new ArrayList<>();

    public NoteAdapter(OnNoteLongClick onNoteLongClick) {
        this.onNoteLongClick = onNoteLongClick;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = notes.get(position);
        holder.title.setText(note.title);
        holder.body.setText(note.body);
        holder.date.setText(dateFormat.format(new Date(note.createdAt)));
        holder.itemView.setOnLongClickListener(v -> {
            if (onNoteLongClick != null) {
                onNoteLongClick.onDelete(note);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView body;
        final TextView date;

        NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvNoteTitle);
            body = itemView.findViewById(R.id.tvNoteBody);
            date = itemView.findViewById(R.id.tvNoteDate);
        }
    }
}

