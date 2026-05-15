package com.example.myapplication.Bai3;

public class Student {
    private int id;
    private String mssv, name, className;

    public Student(int id, String mssv, String name, String className) {
        this.id = id; this.mssv = mssv; this.name = name; this.className = className;
    }
    public Student(String mssv, String name, String className) {
        this.mssv = mssv; this.name = name; this.className = className;
    }

    public int getId() { return id; }
    public String getMssv() { return mssv; }
    public String getName() { return name; }
    public String getClassName() { return className; }
}
