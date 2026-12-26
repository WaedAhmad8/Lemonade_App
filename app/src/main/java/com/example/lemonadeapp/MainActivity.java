package com.example.lemonadeapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView lemonImage;
    private TextView instructionText;
    private Random random;

    private int currentStep = 1;
    private int squeezeCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);
        random = new Random();

        updateUI();

        lemonImage.setOnClickListener(v -> handleImageClick());
    }

    private void handleImageClick() {
        if (currentStep == 1) {
            currentStep = 2;
            squeezeCount = random.nextInt(3) + 2;
        } else if (currentStep == 2) {
            squeezeCount--;
            if (squeezeCount == 0) {
                currentStep = 3;
            }
        } else if (currentStep == 3) {
            currentStep = 4;
        } else if (currentStep == 4) {
            currentStep = 1;
        }
        updateUI();
    }

    private void updateUI() {
        if (currentStep == 1) {
            lemonImage.setImageResource(R.drawable.lemon_tree);
            instructionText.setText("Tap the lemon tree to select a lemon");
        } else if (currentStep == 2) {
            lemonImage.setImageResource(R.drawable.lemon_squeeze);
            instructionText.setText("Keep tapping the lemon to squeeze it (" + squeezeCount + ")");
        } else if (currentStep == 3) {
            lemonImage.setImageResource(R.drawable.lemon_drink);
            instructionText.setText("Tap the lemonade to drink it");
        } else if (currentStep == 4) {
            lemonImage.setImageResource(R.drawable.lemon_restart);
            instructionText.setText("Tap the empty glass to start again");
        }
    }
}