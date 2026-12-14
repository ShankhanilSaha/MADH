package com.example.calculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bdot, bcl, bplus, bminus, bmulti, bdiv, beql;
    EditText ET_Result;
    Float v1, v2;
    Boolean add = false, sub = false, multi = false, div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        b1 = findViewById(R.id.btn_one);
        b2 = findViewById(R.id.btn_two);
        b3 = findViewById(R.id.btn_three);
        b4 = findViewById(R.id.btn_four);
        b5 = findViewById(R.id.btn_five);
        b6 = findViewById(R.id.btn_six);
        b7 = findViewById(R.id.btn_seven);
        b8 = findViewById(R.id.btn_eight);
        b9 = findViewById(R.id.btn_nine);
        b0 = findViewById(R.id.btn_zero);
        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clear);
        bplus = findViewById(R.id.btn_plus);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_divide);
        beql = findViewById(R.id.btn_eql);
        ET_Result = findViewById(R.id.ET_Result);

        setDigitClickListener(b1, "1");
        setDigitClickListener(b2, "2");
        setDigitClickListener(b3, "3");
        setDigitClickListener(b4, "4");
        setDigitClickListener(b5, "5");
        setDigitClickListener(b6, "6");
        setDigitClickListener(b7, "7");
        setDigitClickListener(b8, "8");
        setDigitClickListener(b9, "9");
        setDigitClickListener(b0, "0");
        setDigitClickListener(bdot, ".");

        bcl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ET_Result.setText("");
                v1 = null;
                v2 = null;
                add = false;
                sub = false;
                multi = false;
                div = false;
            }
        });

        bplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = ET_Result.getText().toString().trim();
                if (!text.isEmpty()) {
                    v1 = Float.parseFloat(text);
                    add = true;
                    ET_Result.setText(null);
                }
            }
        });

        bminus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = ET_Result.getText().toString().trim();
                if (!text.isEmpty()) {
                    v1 = Float.parseFloat(text);
                    sub = true;
                    ET_Result.setText(null);
                }
            }
        });

        bmulti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = ET_Result.getText().toString().trim();
                if (!text.isEmpty()) {
                    v1 = Float.parseFloat(text);
                    multi = true;
                    ET_Result.setText(null);
                }
            }
        });

        bdiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = ET_Result.getText().toString().trim();
                if (!text.isEmpty()) {
                    v1 = Float.parseFloat(text);
                    div = true;
                    ET_Result.setText(null);
                }
            }
        });

        beql.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = ET_Result.getText().toString().trim();
                if (text.isEmpty() || v1 == null) {
                    return;
                }
                v2 = Float.parseFloat(text);
                if (Boolean.TRUE.equals(add)) {
                    ET_Result.setText(String.valueOf(v1 + v2));
                    add = false;
                } else if (Boolean.TRUE.equals(sub)) {
                    ET_Result.setText(String.valueOf(v1 - v2));
                    sub = false;
                } else if (Boolean.TRUE.equals(multi)) {
                    ET_Result.setText(String.valueOf(v1 * v2));
                    multi = false;
                } else if (Boolean.TRUE.equals(div)) {
                    ET_Result.setText(String.valueOf(v1 / v2));
                    div = false;
                }
            }
        });
    }

    private void setDigitClickListener(Button button, final String value) {
        button.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                ET_Result.setText(ET_Result.getText() + value);
            }
        });
    }
}
