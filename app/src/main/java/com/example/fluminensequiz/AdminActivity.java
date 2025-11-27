package com.example.fluminensequiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private QuestionAdapter adapter;
    private QuestionDao dao;
    private ArrayList<Question> questions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        dao = new QuestionDao(this);

        recyclerView = findViewById(R.id.recyclerQuestions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button btnAdd = findViewById(R.id.btnAddQuestion);
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, AddEditQuestionActivity.class);
            startActivity(intent);
        });

        loadQuestions();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadQuestions();
    }

    private void loadQuestions() {
        questions = dao.getAll();

        adapter = new QuestionAdapter(this, questions, new QuestionAdapter.OnItemClickListener() {
            @Override
            public void onEdit(Question q) {
                Intent intent = new Intent(AdminActivity.this, AddEditQuestionActivity.class);
                intent.putExtra("EDIT_ID", q.getId());
                startActivity(intent);
            }

            @Override
            public void onDelete(Question q) {
                new AlertDialog.Builder(AdminActivity.this)
                        .setTitle("Excluir")
                        .setMessage("Deseja excluir esta pergunta?")
                        .setPositiveButton("Sim", (dialog, which) -> {
                            dao.delete(q.getId());
                            loadQuestions();
                        })
                        .setNegativeButton("Não", null)
                        .show();
            }
        });

        recyclerView.setAdapter(adapter);
    }
}
