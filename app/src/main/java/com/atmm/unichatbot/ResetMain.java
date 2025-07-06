package com.atmm.unichatbot;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;

public class ResetMain extends AppCompatActivity {
    private Button resetButten;
    private EditText userNameInput_createStage;
    private MaterialCardView backButten;
    private FirebaseAuth firebaseAuth;

    String Input ;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.reset_main);

        resetButten = findViewById(R.id.resetButten_resetStage);
        resetButten.setOnClickListener(v -> resetButton());
        userNameInput_createStage = findViewById(R.id.userEmailInput_resetStage);
        backButten = findViewById(R.id.cardBackStage_button);
        backButten.setOnClickListener(v -> backButton());




    }

    private void backButton() {
        startActivity(new Intent(this, LogInStage.class));
        finish();
    }

    private Object resetButton() {
        Input = userNameInput_createStage.getText().toString();
        SendOPT sendOPT = new SendOPT(Input);
        if (!Input.isEmpty()) {

             new VerityEmailBottenSheet().show(getSupportFragmentManager(), "verify_email");

        }else {
            Toast.makeText(this, "لم يتم ادخال اي ايميل", Toast.LENGTH_SHORT).show();
        }
        return null;
    }
}
