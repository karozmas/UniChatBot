package com.atmm.unichatbot;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class ResetPass extends AppCompatActivity {
    private MaterialCardView backButten;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.reset_password);
        backButten = findViewById(R.id.cardBackStage_button);
        backButten.setOnClickListener(v -> backButton());

    }

    private void backButton() {
        startActivity(new Intent(this,ResetMain.class));
        finish();
    }
}
