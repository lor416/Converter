package com.example.converter;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DivisionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_division);

        EditText etA = findViewById(R.id.etA);
        EditText etB = findViewById(R.id.etB);
        RadioGroup rgBase = findViewById(R.id.rgBase);
        TextView tvResult = findViewById(R.id.tvResult);

        findViewById(R.id.btnDivide).setOnClickListener(v -> {
            tvResult.setText("Результат:");
            int id = rgBase.getCheckedRadioButtonId();
            int base = id == R.id.base2 ? 2 : id == R.id.base8 ? 8 : 10;

            try {
                long a = Long.parseLong(etA.getText().toString().trim(), base);
                long b = Long.parseLong(etB.getText().toString().trim(), base);
                if (b == 0) {
                    Boom.show(this, "Недопустимая операция: деление на 0!");
                    return;
                }
                tvResult.setText("Частное: " + Long.toString(a / b, base)
                        + "\nОстаток: " + Long.toString(a % b, base));
            } catch (NumberFormatException e) {
                Boom.show(this, "Введите оба числа в системе " + base);
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}