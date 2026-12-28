package com.example.tiptime;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.switchmaterial.SwitchMaterial;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText edtBill, edtPercent;
    private SwitchMaterial swRound;
    private TextView txtTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtBill = (EditText) findViewById(R.id.edtBill);
        edtPercent = (EditText) findViewById(R.id.edtPercent);
        swRound = (SwitchMaterial) findViewById(R.id.swRound);
        txtTip = (TextView) findViewById(R.id.txtTip);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int st, int c, int a) { }

            @Override
            public void onTextChanged(CharSequence s, int st, int b, int c) { }

            @Override
            public void afterTextChanged(Editable s) {
                calculate();
            }
        };
        edtBill.addTextChangedListener(watcher);
        edtPercent.addTextChangedListener(watcher);

        swRound.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton b, boolean checked) {
                calculate();
            }
        });
        calculate();
    }

    private void calculate() {
        double bill = parse(edtBill.getText().toString());
        double percent = parse(edtPercent.getText().toString());
        double tip = bill * percent / 100.0;
        if (swRound.isChecked()) {
            tip = Math.ceil(tip);
        }
        txtTip.setText(getString(R.string.tip_amount, String.format(Locale.US, "%.2f", tip)));
    }

    private double parse(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}