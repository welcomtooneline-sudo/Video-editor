package com.test.calc;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    private EditText first, second;
    private TextView result;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        first = findViewById(R.id.a);
        second = findViewById(R.id.b);
        result = findViewById(R.id.result);

        findViewById(R.id.add).setOnClickListener(v -> calculate('+'));
        findViewById(R.id.sub).setOnClickListener(v -> calculate('-'));
        findViewById(R.id.mul).setOnClickListener(v -> calculate('*'));
        findViewById(R.id.div).setOnClickListener(v -> calculate('/'));
        findViewById(R.id.clear).setOnClickListener(v -> {
            first.setText("");
            second.setText("");
            result.setText("ফলাফল");
            first.requestFocus();
        });
    }

    private void calculate(char op) {
        double a, b;
        try {
            a = Double.parseDouble(first.getText().toString());
            b = Double.parseDouble(second.getText().toString());
        } catch (NumberFormatException e) {
            result.setText("দুটি সঠিক সংখ্যা লিখুন");
            return;
        }
        if (op == '/' && b == 0) {
            result.setText("শূন্য দিয়ে ভাগ করা যায় না");
            return;
        }
        double r;
        if (op == '+') r = a + b;
        else if (op == '-') r = b - a;
        else if (op == '*') r = a * b;
        else r = a / b;
        result.setText(String.valueOf(r));
    }
}
