package com.atmm.unichatbot;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;
import com.google.firebase.auth.FirebaseAuth;

public class LogInStage extends AppCompatActivity {
    private EditText EmailEditText, PassEditText ;
    private TextView ForGetPass, CreateAcc;
    private Button loginButten;
    private MaterialCardView backButten;

    private FirebaseAuth firebaseAuth;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.log_in_main);
        ForGetPass = findViewById(R.id.forGetPass_textView_logInStage);
        EmailEditText = findViewById(R.id.userEmailInput_loginStage);
        PassEditText = findViewById(R.id.userPassInput_LoginStage);
        loginButten = findViewById(R.id.loginButten_loginStage);
        CreateAcc = findViewById(R.id.createAcc_textView_logInStage);
        backButten = findViewById(R.id.cardBackStage_button);

        firebaseAuth = FirebaseAuth.getInstance(); // تهيئة Firebase Auth

        loginButten.setOnClickListener(v -> loginButton());
   backButten.setOnClickListener(v -> backButton());
        ForGetPass.setOnClickListener(v -> ForgetPass());
        CreateAcc.setOnClickListener(v -> CreateAcc());

    }

    private void CreateAcc() {
        startActivity(new Intent(this,CreateStage.class));
        finish();
    }

    private void ForgetPass() {
        startActivity(new Intent(this, ResetMain.class));
        finish();
    }

    private void backButton() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void loginButton() {
        String email = EmailEditText.getText().toString();
        String password = PassEditText.getText().toString();
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "الرجاء إدخال البريد وكلمة المرورwqeqwe", Toast.LENGTH_SHORT).show();
            return;
        }
        firebaseAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(this, "تم تسجيل الدخول", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, HomeActivity.class));
                finish();
            }else {
                Toast.makeText(this, "فشل الدخول: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
            }
        });

    }}
