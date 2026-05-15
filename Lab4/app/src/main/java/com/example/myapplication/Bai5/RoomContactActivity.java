package com.example.myapplication.Bai5;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class RoomContactActivity extends AppCompatActivity {
    private ContactDao contactDao;
    private List<String> displayList = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_contact);

        AppDatabase db = AppDatabase.getInstance(this);
        contactDao = db.contactDao();

        ListView lv = findViewById(R.id.lv_room_contact);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        lv.setAdapter(adapter);

        // 1. Lắng nghe dữ liệu tự động qua LiveData
        contactDao.getAllContacts().observe(this, contacts -> {
            displayList.clear();
            for (Contact c : contacts) {
                displayList.add(c.getName() + " - " + c.getPhoneNumber());
            }
            adapter.notifyDataSetChanged(); // UI tự thay đổi khi DB đổi
        });

        // 2. Thêm dữ liệu mẫu (Phải chạy trên luồng phụ - Background Thread)
        findViewById(R.id.btn_add_room).setOnClickListener(v -> {
            Executors.newSingleThreadExecutor().execute(() -> {
                contactDao.insert(new Contact("User Room " + (displayList.size() + 1), "0123456"));
            });
        });
    }
}
