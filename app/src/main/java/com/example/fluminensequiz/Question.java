package com.example.fluminensequiz;

import java.util.List;

public class Question {

    private int id; // usado apenas quando vem do BD
    private String text;
    private List<String> options;
    private int answerIndex;

    public Question(int id, String text, List<String> options, int answerIndex) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.answerIndex = answerIndex;
    }

    public Question(String text, List<String> options, int answerIndex) {
        this.text = text;
        this.options = options;
        this.answerIndex = answerIndex;
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public List<String> getOptions() { return options; }
    public int getAnswerIndex() { return answerIndex; }

    public void setId(int id) { this.id = id; }
}
