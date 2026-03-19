package com.example.attendance;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class AdminDashboardActivity extends AppCompatActivity {

    MaterialCardView cardEmployees;
    MaterialCardView cardAttendance;
    MaterialCardView cardReport;
    MaterialCardView cardLeaves;
    MaterialCardView cardLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // ánh xạ các card
        cardEmployees = findViewById(R.id.cardEmployees);
        cardAttendance = findViewById(R.id.cardAttendance);
        cardReport = findViewById(R.id.cardReport);
        cardLeaves = findViewById(R.id.cardLeaves);
        cardLogout = findViewById(R.id.cardLogout);

        // mở danh sách nhân viên
        cardEmployees.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, EmployeeListActivity.class);
            startActivity(intent);
        });
//
//        // mở trang chấm công
//        cardAttendance.setOnClickListener(v -> {
//            Intent intent = new Intent(AdminDashboardActivity.this, AttendanceActivity.class);
//            startActivity(intent);
//        });
//
//        // mở trang báo cáo
//        cardReport.setOnClickListener(v -> {
//            Intent intent = new Intent(AdminDashboardActivity.this, ReportActivity.class);
//            startActivity(intent);
//        });
//
////        // mở trang nghỉ phép
////        cardLeaves.setOnClickListener(v -> {
////            Intent intent = new Intent(AdminDashboardActivity.this, LeaveActivity.class);
////            startActivity(intent);
////        });

        // đăng xuất
        cardLogout.setOnClickListener(v -> {

            Toast.makeText(this,"Đã đăng xuất",Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(AdminDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

    }
}