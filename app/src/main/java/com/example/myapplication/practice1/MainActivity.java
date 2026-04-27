package com.example.myapplication.practice1;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_practice_one);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        (findViewById(R.id.btnSubmit)).setOnClickListener(evt -> {
            String name = ((EditText) findViewById(R.id.nameInput)).getText().toString();
            String lastName = ((EditText) findViewById(R.id.lastNameInput)).getText().toString();

            if (!name.isEmpty() && !lastName.isEmpty()) {
                ((TextView) findViewById(R.id.textResult)).setText(String.format("%s %s", name, lastName));
            }
        });
    }
}