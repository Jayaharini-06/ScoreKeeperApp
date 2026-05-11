package com.example.scorekeeperapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView teamAScore, teamBScore;

    int scoreA = 0;
    int scoreB = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        teamAScore = findViewById(R.id.teamAScore);
        teamBScore = findViewById(R.id.teamBScore);

        Button btnA1 = findViewById(R.id.btnA1);
        Button btnA2 = findViewById(R.id.btnA2);
        Button btnA3 = findViewById(R.id.btnA3);

        Button btnB1 = findViewById(R.id.btnB1);
        Button btnB2 = findViewById(R.id.btnB2);
        Button btnB3 = findViewById(R.id.btnB3);

        Button btnReset = findViewById(R.id.btnReset);

        btnA1.setOnClickListener(v -> {
            scoreA += 1;
            teamAScore.setText(String.valueOf(scoreA));
        });

        btnA2.setOnClickListener(v -> {
            scoreA += 2;
            teamAScore.setText(String.valueOf(scoreA));
        });

        btnA3.setOnClickListener(v -> {
            scoreA += 3;
            teamAScore.setText(String.valueOf(scoreA));
        });

        btnB1.setOnClickListener(v -> {
            scoreB += 1;
            teamBScore.setText(String.valueOf(scoreB));
        });

        btnB2.setOnClickListener(v -> {
            scoreB += 2;
            teamBScore.setText(String.valueOf(scoreB));
        });

        btnB3.setOnClickListener(v -> {
            scoreB += 3;
            teamBScore.setText(String.valueOf(scoreB));
        });

        btnReset.setOnClickListener(v -> {

            scoreA = 0;
            scoreB = 0;

            teamAScore.setText("0");
            teamBScore.setText("0");
        });
    }
}