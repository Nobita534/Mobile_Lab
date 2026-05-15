package com.example.lab3; // Đổi lại đúng tên package của cậu nhé

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class EmpFragment extends Fragment {
    private String name, position, email;

    // Constructor nhận dữ liệu truyền vào
    public EmpFragment(String name, String position, String email) {
        this.name = name;
        this.position = position;
        this.email = email;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_emp, container, false);

        TextView tvName = view.findViewById(R.id.tv_name);
        TextView tvPosition = view.findViewById(R.id.tv_position);
        TextView tvEmail = view.findViewById(R.id.tv_email);

        tvName.setText(name);
        tvPosition.setText("Position: " + position);
        tvEmail.setText("Email: " + email);

        return view;
    }
}