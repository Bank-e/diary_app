package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DBNAME = "UserDB.db";

    public DatabaseHelper(Context context) {
        super(context, "UserDB.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDB) {
        // สร้างตาราง users
        MyDB.execSQL("create Table users(username TEXT primary key, email TEXT, password TEXT, birthdate TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDB, int i, int i1) {
        MyDB.execSQL("drop Table if exists users");
    }

    // ฟังก์ชันบันทึกข้อมูล (ใช้ในหน้า BirthDate)
    public Boolean insertUser(String username, String email, String password, String birthdate){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        ContentValues contentValues= new ContentValues();
        contentValues.put("username", username);
        contentValues.put("email", email);
        contentValues.put("password", password);
        contentValues.put("birthdate", birthdate);
        long result = MyDB.insert("users", null, contentValues);
        return result != -1;
    }

    // ฟังก์ชันเช็คว่ามี username นี้หรือยัง (ใช้ในหน้า Signup)
    public Boolean checkUsername(String username) {
        SQLiteDatabase MyDB = this.getWritableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where username = ?", new String[]{username});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // ฟังก์ชันเช็ค Login (ใช้ในหน้า Login)
    public Boolean checkLogin(String username, String password){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where username = ? and password = ?", new String[]{username, password});
        boolean result = cursor.getCount() > 0;
        cursor.close();
        return result;
    }
}