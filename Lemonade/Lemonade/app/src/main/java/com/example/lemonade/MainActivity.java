package com.example.lemonade;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int SELECT = 1, SQUEEZE = 2, DRINK = 3, RESTART = 4;

    private final Random random = new Random();
    private ImageView imgLemon;
    private TextView txtStep;
    private int step = SELECT;
    private int squeezeCount = 0;
    private int squeezeTarget = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgLemon = (ImageView) findViewById(R.id.imgLemon);
        txtStep = (TextView) findViewById(R.id.txtStep);

        if (savedInstanceState != null) {
            step = savedInstanceState.getInt("step", SELECT);
            squeezeCount = savedInstanceState.getInt("count", 0);
            squeezeTarget = savedInstanceState.getInt("target", 0);
        }
        updateUi();

        imgLemon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (step) {
                    case SELECT:
                        step = SQUEEZE;
                        squeezeCount = 0;
                        squeezeTarget = 2 + random.nextInt(4); // من 2 إلى 5 ضغطات
                        break;
                    case SQUEEZE:
                        squeezeCount++;
                        if (squeezeCount >= squeezeTarget) step = DRINK;
                        break;
                    case DRINK:
                        step = RESTART;
                        break;
                    default:
                        step = SELECT;
                }
                updateUi();
            }
        });
    }

    private void updateUi() {
        int image;
        int text;
        switch (step) {
            case SELECT:
                image = R.drawable.lemon_tree;
                text = R.string.lemon_select;
                break;
            case SQUEEZE:
                image = R.drawable.lemon_squeeze;
                text = R.string.lemon_squeeze;
                break;
            case DRINK:
                image = R.drawable.lemon_drink;
                text = R.string.lemon_drink;
                break;
            default:
                image = R.drawable.lemon_restart;
                text = R.string.lemon_restart;
        }
        imgLemon.setImageResource(image);
        imgLemon.setContentDescription(getString(text));
        txtStep.setText(text);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("step", step);
        outState.putInt("count", squeezeCount);
        outState.putInt("target", squeezeTarget);
    }
}