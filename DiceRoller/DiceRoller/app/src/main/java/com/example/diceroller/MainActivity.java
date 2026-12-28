package com.example.diceroller;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private final int[] diceImages = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };
    private final Random random = new Random();
    private ImageView imgDice;
    private int result = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgDice = (ImageView) findViewById(R.id.imgDice);
        Button btnRoll = (Button) findViewById(R.id.btnRoll);

        if (savedInstanceState != null) {
            result = savedInstanceState.getInt("result", 1);
        }
        showDice();

        btnRoll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                result = random.nextInt(6) + 1; // رقم من 1 إلى 6
                showDice();
            }
        });
    }

    private void showDice() {
        imgDice.setImageResource(diceImages[result - 1]);
        imgDice.setContentDescription(String.valueOf(result));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("result", result);
    }
}