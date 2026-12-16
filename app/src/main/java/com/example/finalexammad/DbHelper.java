package com.example.finalexammad;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {

    public DbHelper(Context context) {
        super(context, "konsultasi.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, name TEXT, password TEXT, role TEXT)");
        db.execSQL("CREATE TABLE consultations (id INTEGER PRIMARY KEY AUTOINCREMENT, student_id INTEGER, lecturer_id INTEGER, date TEXT, topic TEXT, detail TEXT, feedback TEXT DEFAULT '', status TEXT DEFAULT 'Pending')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS consultations");
        onCreate(db);
    }
}