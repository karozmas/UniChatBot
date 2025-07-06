package com.atmm.unichatbot;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.auth.FirebaseAuth;

public class CreateStage extends AppCompatActivity {
    private EditText userName, EmailEditText, PassEditText;
    private Button CreateButten;
    private TextView logIn_textView;
    private MaterialCardView backButten;

    private FirebaseAuth firebaseAuth;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_in_main);

        userName = findViewById(R.id.userNameInput_createStage);
    EmailEditText = findViewById(R.id.userEmailInput__createStage);
    PassEditText = findViewById(R.id.userPassInput_createStage);
    CreateButten = findViewById(R.id.createButten_createStage);
    backButten = findViewById(R.id.cardBackStage_button);
    logIn_textView = findViewById(R.id.logIn_textView_createStage);

    firebaseAuth = FirebaseAuth.getInstance();

    CreateButten.setOnClickListener(v -> registerUser());
    backButten.setOnClickListener(v -> backButton());
    logIn_textView.setOnClickListener(v -> logInButton());
    }

    private void logInButton() {
        startActivity(new Intent (this, LogInStage.class));
        finish();
    }

    private void backButton() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }


    private void registerUser() {
        String email = EmailEditText.getText().toString();
        String name = userName.getText().toString();
        String password = PassEditText.getText().toString();
        if (name.isEmpty() || email.isEmpty() || password.length() < 6) {
            Toast.makeText(this, "يرجى تعبئة كل الحقول وكلمة مرور ٦ أحرف على الأقل", Toast.LENGTH_SHORT).show();
            return;
        }
        firebaseAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(this, "تم إنشاء الحساب", Toast.LENGTH_SHORT).show();
                // مثلاً: الانتقال إلى الصفحة الرئيسية
                startActivity(new Intent(this, MainActivity.class));
                finish();

            }else {
                Toast.makeText(this, "خطأ: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
            }
        });

    }}
