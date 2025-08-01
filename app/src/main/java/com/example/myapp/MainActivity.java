package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText numberInput;
    private TextView resultText;
    private Button guessButton;
    private int randomNumber;

    @Override
    protected void onCreate(Bundle savedInstance) {

        super.onCreate(savedInstance);
        setContentView(R.layout.activity_main);

        // init ui elements
        numberInput = findViewById(R.id.numberInput);
        resultText = findViewById(R.id.resultText);
        guessButton = findViewById(R.id.guessButton);

        randomNumber = new Random().nextInt(10) + 1;

        // logic
        guessButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String input = numberInput.getText().toString();

                if (input.isEmpty()) {
                    resultText.setText(R.string.empty_input);
                    return;
                }

                int guess = Integer.parseInt(input);

                // out of range
                if (guess < 1 || guess > 10) {
                    resultText.setText(R.string.out_of_range);
                }
                else if (guess == randomNumber) {
                    resultText.setText(R.string.correct_guess);
                    guessButton.setEnabled(false);
                } else if (guess < randomNumber) {
                    resultText.setText(R.string.too_low);
                } else {
                    resultText.setText(R.string.too_high);
                }
            }
        });


    }
}