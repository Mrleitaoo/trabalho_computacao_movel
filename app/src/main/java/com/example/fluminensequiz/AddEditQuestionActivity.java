package com.example.fluminensequiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

public class AddEditQuestionActivity extends AppCompatActivity {

    private EditText edtText, edt1, edt2, edt3, edt4;
    private RadioGroup rgCorrect;
    private Button btnSave;

    private QuestionDao dao;
    private int editId = -1;
    private Question editingQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_question);

        dao = new QuestionDao(this);

        edtText = findViewById(R.id.edtQuestion);
        edt1 = findViewById(R.id.edtOp1);
        edt2 = findViewById(R.id.edtOp2);
        edt3 = findViewById(R.id.edtOp3);
        edt4 = findViewById(R.id.edtOp4);
        rgCorrect = findViewById(R.id.radioGroupAnswer);
        btnSave = findViewById(R.id.btnSave);

        editId = getIntent().getIntExtra("EDIT_ID", -1);

        if (editId != -1) {
            loadEditingQuestion();
        }

        btnSave.setOnClickListener(v -> saveQuestion());
    }

    private void loadEditingQuestion() {
        for (Question q : dao.getAll()) {
            if (q.getId() == editId) {
                editingQuestion = q;
                break;
            }
        }

        if (editingQuestion == null) return;

        edtText.setText(editingQuestion.getText());
        edt1.setText(editingQuestion.getOptions().get(0));
        edt2.setText(editingQuestion.getOptions().get(1));
        edt3.setText(editingQuestion.getOptions().get(2));
        edt4.setText(editingQuestion.getOptions().get(3));

        RadioButton rb = (RadioButton) rgCorrect.getChildAt(editingQuestion.getAnswerIndex());
        rb.setChecked(true);
    }

    private void saveQuestion() {
        String text = edtText.getText().toString().trim();
        String op1 = edt1.getText().toString().trim();
        String op2 = edt2.getText().toString().trim();
        String op3 = edt3.getText().toString().trim();
        String op4 = edt4.getText().toString().trim();
        int checked = rgCorrect.getCheckedRadioButtonId();

        if (text.isEmpty() || op1.isEmpty() || op2.isEmpty() || op3.isEmpty() || op4.isEmpty() || checked == -1) {
            Toast.makeText(this, "Preencha tudo!", Toast.LENGTH_SHORT).show();
            return;
        }

        int answerIndex = rgCorrect.indexOfChild(findViewById(checked));

        Question q;

        if (editId == -1) {
            // nova pergunta
            q = new Question(text, Arrays.asList(op1, op2, op3, op4), answerIndex);
            dao.insert(q);
            Toast.makeText(this, "Pergunta adicionada!", Toast.LENGTH_SHORT).show();
        } else {
            // atualizar pergunta
            q = new Question(editId, text, Arrays.asList(op1, op2, op3, op4), answerIndex);
            dao.update(q);
            Toast.makeText(this, "Pergunta atualizada!", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
