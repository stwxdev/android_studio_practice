package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnPrac1 = findViewById(R.id.btnPrac1);
        btnPrac1.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, com.example.myapplication.practice1.MainActivity.class);
            startActivity(intent);
        });

        Button btnPrac2 = findViewById(R.id.btnPrac2);
        btnPrac2.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, com.example.myapplication.practice2.MainActivity.class);
            startActivity(intent);
        });

        Button btnPrac6 = findViewById(R.id.btnPrac6);
        btnPrac6.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, com.example.myapplication.todo_app.LoginActivity.class);
            startActivity(intent);
        });
    }
}