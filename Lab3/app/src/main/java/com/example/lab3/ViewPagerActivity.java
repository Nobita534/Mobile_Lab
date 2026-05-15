package com.example.lab3; // Giữ nguyên package của cậu

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class ViewPagerActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private int lastPosition = 0;
    private boolean isUserDragging = false;
    private final String[] employeeNames = {
            "Elizabeth Johnson",
            "Catherine Johnson",
            "Henry Johnson",
            "Sophia Johnson"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Link tới file layout xml vừa tạo ở Bước 1
        setContentView(R.layout.activity_view_pager);

        // Ánh xạ đúng ID vp2
        viewPager = findViewById(R.id.vp2);

        // Khởi tạo Adapter từ file EmployeePagerAdapter.java độc lập
        EmployeePagerAdapter adapter = new EmployeePagerAdapter(this);
        viewPager.setAdapter(adapter);
        final int lastPage = adapter.getItemCount() - 1;

        // Hiển thị thông báo khi vuốt chuyển trang
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (isUserDragging && lastPosition == 0 && position == 1) {
                    isUserDragging = false;
                    viewPager.setCurrentItem(lastPage, false);
                    return;
                }
                int safePos = Math.min(position, employeeNames.length - 1);
                String employeeName = employeeNames[safePos];
                Toast.makeText(ViewPagerActivity.this, "Đang xem: " + employeeName, Toast.LENGTH_SHORT).show();
                lastPosition = position;
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                if (state == ViewPager2.SCROLL_STATE_DRAGGING) {
                    isUserDragging = true;
                }
            }
        });

//        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) viewPager.getChildAt(0);
//
//        recyclerView.setOnFlingListener(null);
//
//        androidx.recyclerview.widget.LinearSnapHelper snapHelper = new androidx.recyclerview.widget.LinearSnapHelper();
//        snapHelper.attachToRecyclerView(recyclerView);
    }
}