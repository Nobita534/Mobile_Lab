package com.example.myapplication.Bai3;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {
    private Context context;
    private List<Student> list;
    private OnItemInteractionListener listener;

    public interface OnItemInteractionListener {
        void onEdit(Student student);
        void onDelete(Student student);
    }

    public StudentAdapter(Context context, List<Student> list, OnItemInteractionListener listener) {
        this.context = context; this.list = list; this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_student, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Student s = list.get(position);
        holder.tvName.setText(s.getName());
        holder.tvMssvClass.setText(s.getMssv() + " - " + s.getClassName());

        // Nhấn vào item chuyển sang trang chi tiết
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, StudentDetailActivity.class);
            intent.putExtra("name", s.getName());
            intent.putExtra("mssv", s.getMssv());
            intent.putExtra("class", s.getClassName());
            context.startActivity(intent);
        });

        holder.ivEdit.setOnClickListener(v -> listener.onEdit(s));
        holder.ivDelete.setOnClickListener(v -> listener.onDelete(s));
    }

    @Override
    public int getItemCount() { return list.size(); }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvMssvClass; ImageView ivEdit, ivDelete;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvMssvClass = itemView.findViewById(R.id.tv_mssv_class);
            ivEdit = itemView.findViewById(R.id.iv_edit);
            ivDelete = itemView.findViewById(R.id.iv_delete);
        }
    }
}