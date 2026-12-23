package com.example.converter;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ConverterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_converter);

        EditText etNumber = findViewById(R.id.etNumber);
        RadioGroup rgFrom = findViewById(R.id.rgFrom);
        RadioGroup rgTo = findViewById(R.id.rgTo);
        CheckBox cbNegative = findViewById(R.id.cbNegative);
        TextView tvResult = findViewById(R.id.tvResult);

        findViewById(R.id.btnConvert).setOnClickListener(v -> {
            tvResult.setText("Результат:");
            String text = etNumber.getText().toString().trim();
            if (text.isEmpty()) {
                Boom.show(this, "Введите число!");
                return;
            }

            int from = rgFrom.getCheckedRadioButtonId() == R.id.from2 ? 2
                    : rgFrom.getCheckedRadioButtonId() == R.id.from8 ? 8 : 10;
            int to = rgTo.getCheckedRadioButtonId() == R.id.to2 ? 2
                    : rgTo.getCheckedRadioButtonId() == R.id.to8 ? 8 : 10;

            try {
                long value = Long.parseLong(text, from);
                if (value <= 0 && !cbNegative.isChecked()) {
                    Boom.show(this, "Недопустимый ввод: 0 и отрицательные числа запрещены");
                    return;
                }
                tvResult.setText("Результат: " + Long.toString(value, to));
            } catch (NumberFormatException e) {
                Boom.show(this, "Неверное или слишком большое число для системы " + from);
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}