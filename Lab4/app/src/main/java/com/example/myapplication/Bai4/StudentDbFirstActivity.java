package com.example.myapplication.Bai4;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

public class StudentDbFirstActivity extends AppCompatActivity {
    private String DB_PATH_SUFFIX = "/databases/";
    private SQLiteDatabase database = null;
    private String DATABASE_NAME = "qlsv.db";

    private ListView lvStudent;
    private ArrayList<String> mylist;
    private ArrayAdapter<String> myadapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_db_first);

        // Bước 1: Copy CSDL từ assets vào thư mục Databases của hệ thống
        processCopy();

        // Bước 2: Mở CSDL
        database = openOrCreateDatabase(DATABASE_NAME, MODE_PRIVATE, null);

        // Bước 3: Thiết lập ListView
        lvStudent = findViewById(R.id.lv_student_db_first);
        mylist = new ArrayList<>();
        myadapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, mylist);
        lvStudent.setAdapter(myadapter);

        // Bước 4: Truy vấn và hiển thị
        loadDataFromDb();
    }

    private void loadDataFromDb() {
        // Truy vấn bảng "qlsv" (MSSV - Hoten - Lop)
        Cursor c = database.query("Sinhvien", null, null, null, null, null, null);
        c.moveToFirst();
        while (!c.isAfterLast()) {
            // Ghép chuỗi hiển thị: MSSV - Họ tên - Lớp
            String data = c.getString(0) + " - " + c.getString(2) + " - " + c.getString(1);
            mylist.add(data);
            c.moveToNext();
        }
        c.close();
        myadapter.notifyDataSetChanged();
    }

    private void processCopy() {
        File dbFile = getDatabasePath(DATABASE_NAME);
        if (!dbFile.exists()) {
            try {
                copyDataBaseFromAsset();
                Toast.makeText(this, "Copying success from Assets Folder", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                Toast.makeText(this, e.toString(), Toast.LENGTH_LONG).show();
            }
        }
    }

    private String getDatabasePathPath() {
        return getApplicationInfo().dataDir + DB_PATH_SUFFIX + DATABASE_NAME;
    }

    public void copyDataBaseFromAsset() {
        try {
            InputStream myInput = getAssets().open(DATABASE_NAME);
            String outFileName = getDatabasePathPath();

            // Kiểm tra và tạo thư mục "databases" nếu chưa có
            File f = new File(getApplicationInfo().dataDir + DB_PATH_SUFFIX);
            if (!f.exists()) f.mkdir();

            OutputStream myOutput = new FileOutputStream(outFileName);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = myInput.read(buffer)) > 0) {
                myOutput.write(buffer, 0, length);
            }

            myOutput.flush();
            myOutput.close();
            myInput.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
