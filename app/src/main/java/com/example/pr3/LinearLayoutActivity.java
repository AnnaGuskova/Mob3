package com.example.pr3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LinearLayoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linear);

        // Находим кнопки по ID
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);

        // Обработчик для кнопки 1
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LinearLayoutActivity.this, "Нажата кнопка 1", Toast.LENGTH_SHORT).show();
            }
        });

        // Обработчик для кнопки 2
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LinearLayoutActivity.this, "Нажата кнопка 2", Toast.LENGTH_SHORT).show();
            }
        });

        // Обработчик для кнопки 3
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LinearLayoutActivity.this, "Нажата кнопка 3", Toast.LENGTH_SHORT).show();
            }
        });
    }
}