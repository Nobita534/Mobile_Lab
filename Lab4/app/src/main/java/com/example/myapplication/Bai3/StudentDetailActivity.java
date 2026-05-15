package com.example.myapplication.Bai3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class StudentDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_detail);

        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvMssv = findViewById(R.id.tv_detail_mssv);
        TextView tvClass = findViewById(R.id.tv_detail_class);

        // Lấy dữ liệu từ Intent
        tvName.setText("Họ tên: " + getIntent().getStringExtra("name"));
        tvMssv.setText("MSSV: " + getIntent().getStringExtra("mssv"));
        tvClass.setText("Lớp: " + getIntent().getStringExtra("class"));
    }
}
