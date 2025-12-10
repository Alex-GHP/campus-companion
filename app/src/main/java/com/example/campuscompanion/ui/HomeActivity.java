package com.example.campuscompanion.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.example.campuscompanion.R;
import com.example.campuscompanion.data.SessionManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class HomeActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        currentPage = "home";

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setupToolbar(toolbar);

        String name = SessionManager.getName(this);
        if (name.isEmpty()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        TextView greeting = findViewById(R.id.tvGreeting);
        TextView subtitle = findViewById(R.id.tvSubtitle);
        greeting.setText(getString(R.string.home_greeting, name));
        subtitle.setText(getString(R.string.home_subtitle));

        MaterialButton openNotes = findViewById(R.id.btnOpenNotes);
        openNotes.setOnClickListener(v -> startActivity(new Intent(this, NotesActivity.class)));
    }
}

