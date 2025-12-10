package com.example.campuscompanion.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campuscompanion.R;
import com.example.campuscompanion.data.AppDatabase;
import com.example.campuscompanion.data.Note;
import com.example.campuscompanion.data.NoteDao;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class NotesActivity extends BaseActivity {

    private NoteDao noteDao;
    private NoteAdapter adapter;
    private TextView emptyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        currentPage = "notes";

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setupToolbar(toolbar);

        RecyclerView recyclerView = findViewById(R.id.notesRecycler);
        emptyView = findViewById(R.id.emptyView);
        MaterialButton addButton = findViewById(R.id.btnAddNote);

        adapter = new NoteAdapter(this::confirmDelete);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        noteDao = AppDatabase.getInstance(getApplicationContext()).noteDao();

        noteDao.getAll().observe(this, notes -> {
            adapter.setNotes(notes);
            emptyView.setVisibility(notes == null || notes.isEmpty() ? View.VISIBLE : View.GONE);
        });

        addButton.setOnClickListener(v -> showAddNoteDialog());
    }

    private void showAddNoteDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_note, null, false);
        TextInputEditText titleInput = dialogView.findViewById(R.id.inputTitle);
        TextInputEditText bodyInput = dialogView.findViewById(R.id.inputBody);

        new AlertDialog.Builder(this)
                .setTitle(R.string.notes_add)
                .setView(dialogView)
                .setPositiveButton(R.string.action_save, (dialog, which) -> {
                    String title = titleInput.getText() != null ? titleInput.getText().toString().trim() : "";
                    String body = bodyInput.getText() != null ? bodyInput.getText().toString().trim() : "";

                    if (TextUtils.isEmpty(title)) {
                        Toast.makeText(this, "Titlul este obligatoriu", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    AppDatabase.executor().execute(() -> noteDao.insert(new Note(title, body)));
                })
                .setNegativeButton(android.R.string.cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void confirmDelete(Note note) {
        new AlertDialog.Builder(this)
                .setMessage("Ștergi această notiță?")
                .setPositiveButton(R.string.logout_yes, (dialog, which) -> AppDatabase.executor().execute(() -> noteDao.delete(note)))
                .setNegativeButton(R.string.logout_no, (dialog, which) -> dialog.dismiss())
                .show();
    }
}

