package com.example.fluminensequiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        int score = getIntent().getIntExtra("SCORE", 0);

        TextView scoreText = findViewById(R.id.scoreText);
        scoreText.setText("Sua pontuação: " + score);

        ScoreDao dao = new ScoreDao(this);
        // Atualiza recorde se necessário
        dao.updateRecordIfHigher(score);

        int record = dao.getRecord();

        TextView recordText = findViewById(R.id.recordText);
        recordText.setText("Recorde: " + record);

        Button restartButton = findViewById(R.id.restartButton);
        restartButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
