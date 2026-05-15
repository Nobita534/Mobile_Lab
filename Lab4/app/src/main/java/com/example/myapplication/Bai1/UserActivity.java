package com.example.myapplication.Bai1;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

import java.util.ArrayList;
import java.util.List;

public class UserActivity extends AppCompatActivity {
    private UserDbAdapter dbAdapter;
    private List<String> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        dbAdapter = new UserDbAdapter(this);
        dbAdapter.open();
        dbAdapter.deleteAllUsers(); // Xóa dữ liệu cũ để không bị trùng lặp khi chạy lại

        // Thêm danh sách User mẫu
        for (int i = 0; i < 10; i++) {
            dbAdapter.createUser("Nguyễn Văn An " + i);
        }

        users = getData();
        showData();
    }

    private List<String> getData() {
        List<String> userList = new ArrayList<>();
        Cursor cursor = dbAdapter.getAllUsers();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                int nameIndex = cursor.getColumnIndex(UserDbAdapter.KEY_NAME);
                if (nameIndex != -1) {
                    userList.add(cursor.getString(nameIndex));
                }
            } while (cursor.moveToNext());
            cursor.close();
        }
        return userList;
    }

    private void showData() {
        ListView lvUser = findViewById(R.id.lv_user);
        // Sử dụng item_user đã tạo
        ArrayAdapter<String> userAdapter = new ArrayAdapter<>(this, R.layout.item_user, R.id.tv_user, users);
        lvUser.setAdapter(userAdapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbAdapter.close(); // Đóng CSDL khi thoát
    }
}
