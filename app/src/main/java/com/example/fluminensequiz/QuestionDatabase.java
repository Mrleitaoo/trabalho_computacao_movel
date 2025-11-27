package com.example.fluminensequiz;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class QuestionDatabase extends SQLiteOpenHelper {

    public static final String DB_NAME = "questions.db";
    public static final int DB_VERSION = 1;

    public QuestionDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE questions (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "text TEXT, " +
                        "opt1 TEXT, " +
                        "opt2 TEXT, " +
                        "opt3 TEXT, " +
                        "opt4 TEXT, " +
                        "answer INTEGER)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS questions");
        onCreate(db);
    }
}
