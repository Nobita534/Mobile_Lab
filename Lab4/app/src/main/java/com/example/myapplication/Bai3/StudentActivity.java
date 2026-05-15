package com.example.myapplication.Bai3;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class StudentActivity extends AppCompatActivity {
    private RecyclerView rvStudent;
    private StudentAdapter adapter;
    private List<Student> studentList = new ArrayList<>();
    private StudentDbHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);

        db = new StudentDbHelper(this);
        rvStudent = findViewById(R.id.rv_student);
        rvStudent.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fabAdd = findViewById(R.id.fab_add_student);
        fabAdd.setOnClickListener(v -> showDialogAddEdit(null));

        loadData();
    }

    private void loadData() {
        studentList.clear();
        studentList.addAll(db.getAll());
        adapter = new StudentAdapter(this, studentList, new StudentAdapter.OnItemInteractionListener() {
            @Override
            public void onEdit(Student student) { showDialogAddEdit(student); }

            @Override
            public void onDelete(Student student) {
                db.delete(student.getId());
                loadData(); // Tải lại danh sách
            }
        });
        rvStudent.setAdapter(adapter);
    }

    // Mở Dialog qua AlertBuilder để thêm hoặc sửa
    private void showDialogAddEdit(Student student) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_student, null);
        builder.setView(view);

        EditText edtMssv = view.findViewById(R.id.edt_mssv);
        EditText edtName = view.findViewById(R.id.edt_name);
        EditText edtClass = view.findViewById(R.id.edt_class);

        if (student != null) { // Trạng thái Edit
            edtMssv.setText(student.getMssv());
            edtName.setText(student.getName());
            edtClass.setText(student.getClassName());
        }

        builder.setTitle(student == null ? "Thêm Sinh Viên" : "Sửa Sinh Viên")
                .setPositiveButton("Lưu", (dialog, which) -> {
                    String mssv = edtMssv.getText().toString();
                    String name = edtName.getText().toString();
                    String cls = edtClass.getText().toString();

                    if (student == null) db.insert(new Student(mssv, name, cls));
                    else db.update(new Student(student.getId(), mssv, name, cls));

                    loadData();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}