package com.example.myapplication.Bai3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class StudentDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "student_db";
    private static final String TABLE_NAME = "students";

    public StudentDbHelper(Context context) { super(context, DB_NAME, null, 1); }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (id INTEGER PRIMARY KEY AUTOINCREMENT, mssv TEXT, name TEXT, class_name TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME); onCreate(db);
    }

    public void insert(Student s) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("mssv", s.getMssv()); cv.put("name", s.getName()); cv.put("class_name", s.getClassName());
        db.insert(TABLE_NAME, null, cv); db.close();
    }

    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
        if (c.moveToFirst()) {
            do { list.add(new Student(c.getInt(0), c.getString(1), c.getString(2), c.getString(3))); } while (c.moveToNext());
        }
        c.close(); return list;
    }

    public void update(Student s) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("mssv", s.getMssv()); cv.put("name", s.getName()); cv.put("class_name", s.getClassName());
        db.update(TABLE_NAME, cv, "id=?", new String[]{String.valueOf(s.getId())});
    }

    public void delete(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)}); db.close();
    }
}
