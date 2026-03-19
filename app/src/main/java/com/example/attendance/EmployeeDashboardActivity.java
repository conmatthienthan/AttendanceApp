package com.example.attendance;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class EmployeeDashboardActivity extends AppCompatActivity {

    MaterialCardView cardCheckIn, cardLeaveRequest, cardHistory, cardLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_dashboard);

        // ánh xạ
        cardCheckIn = findViewById(R.id.cardCheckIn);
        cardLeaveRequest = findViewById(R.id.cardLeaveRequest);
        cardHistory = findViewById(R.id.cardHistory);
        cardLogout = findViewById(R.id.cardLogout);

        // ===== CLICK =====

        // Check In / Out
//        cardCheckIn.setOnClickListener(v -> {
//            Intent intent = new Intent(this, CheckInActivity.class);
//            startActivity(intent);
//        });

        // Leave Request
        cardLeaveRequest.setOnClickListener(v -> {
            Intent intent = new Intent(this, LeaveRequestActivity.class);
            startActivity(intent);
        });

//        // History
//        cardHistory.setOnClickListener(v -> {
//            Intent intent = new Intent(this, HistoryActivity.class);
//            startActivity(intent);
//        });

        // Logout
        cardLogout.setOnClickListener(v -> {
            finish(); // quay về login
        });
    }
}