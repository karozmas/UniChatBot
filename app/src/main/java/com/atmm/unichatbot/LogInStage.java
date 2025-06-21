package com.atmm.unichatbot;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class LogInStage extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.log_in_main);


    Button backButten = findViewById(R.id.logS_back_button);
    backButten.setOnClickListener(new View.OnClickListener() {


        @Override
        public void onClick(View v) {
            Intent intent = new Intent(LogInStage.this, MainActivity.class);
            startActivity(intent);
        }
    });


}}
