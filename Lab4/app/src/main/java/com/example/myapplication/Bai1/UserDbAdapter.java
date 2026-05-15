package com.example.myapplication.Bai1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class UserDbAdapter {
    public static final String KEY_ID = "id";
    public static final String KEY_NAME = "name";

    private static final String DATABASE_NAME = "UserDatabase";
    private static final String DATABASE_TABLE = "users";
    private static final int DATABASE_VERSION = 1;

    private final Context context;
    private UserDatabaseHelper dbHelper;
    private SQLiteDatabase sqLiteDatabase;

    public UserDbAdapter(Context ctx) {
        this.context = ctx;
    }

    public UserDbAdapter open() {
        dbHelper = new UserDatabaseHelper(context, DATABASE_NAME, null, DATABASE_VERSION);
        sqLiteDatabase = dbHelper.getWritableDatabase();
        return this;
    }

    public void close() {
        dbHelper.close();
    }

    public long createUser(String name) {
        ContentValues initialValues = new ContentValues();
        initialValues.put(KEY_NAME, name);
        return sqLiteDatabase.insert(DATABASE_TABLE, null, initialValues);
    }

    public boolean deleteAllUsers() {
        return sqLiteDatabase.delete(DATABASE_TABLE, null, null) > 0;
    }

    public Cursor getAllUsers() {
        return sqLiteDatabase.query(DATABASE_TABLE, new String[]{KEY_ID, KEY_NAME}, null, null, null, null, null);
    }
}
