package com.example.fluminensequiz;

import java.util.ArrayList;
import java.util.Arrays;

public class QuestionBank {

    public static ArrayList<Question> getDefaultQuestions() {
        ArrayList<Question> list = new ArrayList<>();

        list.add(new Question(
                "Em que ano o Fluminense foi fundado?",
                Arrays.asList("1902", "1900", "1901", "1905"),
                0
        ));

        list.add(new Question(
                "Quem é o maior artilheiro da história do Fluminense?",
                Arrays.asList("Fred", "Telê Santana", "Waldo", "Assis"),
                2
        ));

        list.add(new Question(
                "Onde o Fluminense manda seus jogos?",
                Arrays.asList("São Januário", "Maracanã", "Nilton Santos", "Morumbi"),
                1
        ));

        return list;
    }
}
