package com.example.fluminensequiz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.Arrays;

public class QuestionDao {

    private QuestionDatabase dbHelper;

    public QuestionDao(Context context) {
        dbHelper = new QuestionDatabase(context);
    }

    public void insert(Question q) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("text", q.getText());
        cv.put("opt1", q.getOptions().get(0));
        cv.put("opt2", q.getOptions().get(1));
        cv.put("opt3", q.getOptions().get(2));
        cv.put("opt4", q.getOptions().get(3));
        cv.put("answer", q.getAnswerIndex());

        db.insert("questions", null, cv);
    }

    public void update(Question q) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("text", q.getText());
        cv.put("opt1", q.getOptions().get(0));
        cv.put("opt2", q.getOptions().get(1));
        cv.put("opt3", q.getOptions().get(2));
        cv.put("opt4", q.getOptions().get(3));
        cv.put("answer", q.getAnswerIndex());

        db.update("questions", cv, "id=?", new String[]{String.valueOf(q.getId())});
    }

    public void delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("questions", "id=?", new String[]{String.valueOf(id)});
    }

    public ArrayList<Question> getAll() {
        ArrayList<Question> list = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM questions", null);

        if (c.moveToFirst()) {
            do {
                list.add(new Question(
                        c.getInt(0),
                        c.getString(1),
                        Arrays.asList(
                                c.getString(2),
                                c.getString(3),
                                c.getString(4),
                                c.getString(5)
                        ),
                        c.getInt(6)
                ));
            } while (c.moveToNext());
        }

        c.close();
        return list;
    }
}
