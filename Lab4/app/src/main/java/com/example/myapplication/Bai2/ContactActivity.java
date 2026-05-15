package com.example.myapplication.Bai2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

import java.util.List;

public class ContactActivity extends AppCompatActivity {
    private ContactDatabaseHandler db;
    private ListView lvContact;
    private List<Contact> contactsList;
    private ArrayAdapter<Contact> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        lvContact = findViewById(R.id.lv_contact);
        db = new ContactDatabaseHandler(this);

        // Thêm dữ liệu mẫu nếu DB trống
        if (db.getAllContacts().isEmpty()) {
            Log.d("Insert: ", "Inserting..");
            db.addContact(new Contact("Ravi", "9100000000"));
            db.addContact(new Contact("Srinivas", "9199999999"));
            db.addContact(new Contact("Tommy", "9522222222"));
            db.addContact(new Contact("Karthik", "9533333333"));
        }

        // Tải dữ liệu và hiển thị lên ListView
        loadData();

        // Xử lý sự kiện nhấn giữ (Long Click) để xóa
        lvContact.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Contact selectedContact = contactsList.get(position);

                // Xóa khỏi DB
                db.deleteContact(selectedContact);

                // Xóa khỏi list và cập nhật UI
                contactsList.remove(position);
                adapter.notifyDataSetChanged();

                Toast.makeText(ContactActivity.this, "Đã xóa: " + selectedContact.getName(), Toast.LENGTH_SHORT).show();
                return true; // Trả về true để không bị trigger thêm sự kiện click thông thường
            }
        });
    }

    private void loadData() {
        Log.d("Reading: ", "Reading all contacts..");
        contactsList = db.getAllContacts();

        // Sử dụng layout mặc định của Android cho List item
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactsList);
        lvContact.setAdapter(adapter);
    }
}