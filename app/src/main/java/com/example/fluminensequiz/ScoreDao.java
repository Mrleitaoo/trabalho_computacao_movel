package com.example.fluminensequiz;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.content.ContentValues;

public class ScoreDao {

    private SQLiteDatabase db;

    public ScoreDao(Context ctx) {
        ScoreDatabase helper = new ScoreDatabase(ctx);
        db = helper.getWritableDatabase();
    }

    public int getRecord() {
        Cursor c = db.rawQuery("SELECT record FROM score LIMIT 1", null);

        if (c.moveToFirst()) return c.getInt(0);
        return 0;
    }

    public void updateRecordIfHigher(int newScore) {
        int record = getRecord();

        if (newScore > record) {
            ContentValues cv = new ContentValues();
            cv.put("record", newScore);
            db.update("score", cv, null, null);
        }
    }
}
