package com.example.pr3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnLinear = findViewById(R.id.btnLinear);
        Button btnTable = findViewById(R.id.btnTable);
        Button btnFrame = findViewById(R.id.btnFrame);
        Button btnRelative = findViewById(R.id.btnRelative);
        Button btnConstraint = findViewById(R.id.btnConstraint);
        Button btnGrid = findViewById(R.id.btnGrid);
        Button btnProgrammatic = findViewById(R.id.btnProgrammatic);
        Button btnCombined = findViewById(R.id.btnCombined);
        Button btnStyles = findViewById(R.id.btnStyles);

        btnLinear.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, LinearLayoutActivity.class)));
        btnTable.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, TableLayoutActivity.class)));
        btnFrame.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, FrameLayoutActivity.class)));
        btnRelative.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, RelativeLayoutActivity.class)));
        btnConstraint.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ConstraintLayoutActivity.class)));
        btnGrid.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, GridLayoutActivity.class)));
        btnProgrammatic.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ProgrammaticLayoutActivity.class)));
        btnCombined.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CombinedLayoutActivity.class)));
        btnStyles.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, StylesActivity.class)));
    }
}