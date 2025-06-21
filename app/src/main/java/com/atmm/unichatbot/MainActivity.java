package com.atmm.unichatbot; // استبدل هذا باسم الحزمة الخاص بتطبيقك

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
// إذا كنت ستستخدم عناصر واجهة المستخدم، قد تحتاج إلى استيرادها
// import android.widget.Button;
// import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



        // هنا تقوم بتعيين واجهة المستخدم (Layout) لهذه الـ Activity
        // ملف الواجهة عادةً ما يكون موجودًا في res/layout/activity_main.xml
        setContentView(R.layout.activity_main);
        Button logButton     = findViewById(R.id.main_log_butten);
        Button createButton = findViewById(R.id.main_singup__butten);
        logButton.setOnClickListener(new View.OnClickListener()  {

            @Override
            public void onClick(View v) {
            Intent intent = new Intent(MainActivity.this, LogInStage.class);
            startActivity(intent);

            }

        });
        createButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,CreateStage.class);
                startActivity(intent);
            }
        });
        // يمكنك تهيئة عناصر واجهة المستخدم وإضافة مستمعي الأحداث هنا
        // مثال:
        // TextView welcomeText = findViewById(R.id.welcome_text);
        // Button myButton = findViewById(R.id.my_button);
        //
        // if (welcomeText != null) {
        //     welcomeText.setText("مرحبًا من Java!");
        // }
        //
        // if (myButton != null) {
        //     myButton.setOnClickListener(v -> {
        //         // التعامل مع نقرة الزر
        //         if (welcomeText != null) {
        //             welcomeText.setText("تم الضغط على الزر!");
        //         }
        //     });
        // }
    }

    // يمكنك تجاوز (override) دوال دورة الحياة الأخرى هنا إذا لزم الأمر
    // @Override
    // protected void onStart() {
    //     super.onStart();
    // }

    // @Override
    // protected void onResume() {
    //     super.onResume();
    // }

    // ... وهكذا
}