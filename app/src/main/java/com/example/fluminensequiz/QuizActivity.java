package com.example.fluminensequiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private int score = 0;
    private int currentQuestion = 0;

    private TextView questionText;
    private RadioGroup optionsGroup;
    private Button nextButton;

    private ArrayList<Question> questions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        optionsGroup = findViewById(R.id.optionsGroup);
        nextButton = findViewById(R.id.nextButton);

        QuestionDao dao = new QuestionDao(this);
        questions = dao.getAll();

        if (questions.isEmpty()) {
            questions = QuestionBank.getDefaultQuestions();
        }

        loadQuestion();

        nextButton.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Selecione uma opção", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedIndex = optionsGroup.indexOfChild(findViewById(selectedId));

            if (selectedIndex == questions.get(currentQuestion).getAnswerIndex()) {
                score++;
            }

            currentQuestion++;

            if (currentQuestion < questions.size()) {
                loadQuestion();
            } else {
                Intent i = new Intent(this, ResultActivity.class);
                i.putExtra("SCORE", score);
                startActivity(i);
                finish();
            }
        });
    }

    private void loadQuestion() {
        Question q = questions.get(currentQuestion);

        questionText.setText(q.getText());
        optionsGroup.clearCheck();

        for (int i = 0; i < 4; i++) {
            RadioButton rb = (RadioButton) optionsGroup.getChildAt(i);
            rb.setText(q.getOptions().get(i));
        }
    }
}
