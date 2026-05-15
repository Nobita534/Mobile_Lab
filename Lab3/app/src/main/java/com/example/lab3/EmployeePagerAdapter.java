package com.example.lab3;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class EmployeePagerAdapter extends FragmentStateAdapter {

    private static final String[] NAMES = {
            "Elizabeth Johnson",
            "Catherine Johnson",
            "Henry Johnson",
            "Sophia Johnson"
    };
    private static final String[] TITLES = {
            "Project Manager",
            "President of Sales",
            "Sales Leader",
            "HR Director"
    };
    private static final String[] EMAILS = {
            "elizabethjohnson@example.com",
            "catherinejohnson@example.com",
            "henryjohnson@example.com",
            "sophiajohnson@example.com"
    };

    public EmployeePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Dựa vào vị trí trang để trả về Fragment chứa thông tin tương ứng
        int safePos = Math.min(position, NAMES.length - 1);
        return new EmpFragment(NAMES[safePos], TITLES[safePos], EMAILS[safePos]);
    }

    @Override
    public int getItemCount() {
        return NAMES.length; // Tổng cộng 4 trang
    }
}