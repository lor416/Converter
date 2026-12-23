package com.example.converter;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnConverter).setOnClickListener(v ->
                startActivity(new Intent(this, ConverterActivity.class)));
        findViewById(R.id.btnDivision).setOnClickListener(v ->
                startActivity(new Intent(this, DivisionActivity.class)));
    }
}