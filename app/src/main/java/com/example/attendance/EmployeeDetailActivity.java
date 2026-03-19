package com.example.attendance;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EmployeeDetailActivity extends AppCompatActivity {

    TextView txtCode, txtName, txtGender, txtDOB, txtPhone,
            txtEmail, txtAddress, txtDepartment, txtPosition, txtHireDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_detail);

        txtCode = findViewById(R.id.txtCode);
        txtName = findViewById(R.id.txtName);
        txtGender = findViewById(R.id.txtGender);
        txtDOB = findViewById(R.id.txtDOB);
        txtPhone = findViewById(R.id.txtPhone);
        txtEmail = findViewById(R.id.txtEmail);
        txtAddress = findViewById(R.id.txtAddress);
        txtDepartment = findViewById(R.id.txtDepartment);
        txtPosition = findViewById(R.id.txtPosition);
        txtHireDate = findViewById(R.id.txtHireDate);

        txtCode.setText("Code: " + getIntent().getStringExtra("employee_code"));
        txtName.setText("Name: " + getIntent().getStringExtra("full_name"));
        txtGender.setText("Gender: " + getIntent().getStringExtra("gender"));
        txtDOB.setText("DOB: " + getIntent().getStringExtra("date_of_birth"));
        txtPhone.setText("Phone: " + getIntent().getStringExtra("phone"));
        txtEmail.setText("Email: " + getIntent().getStringExtra("email"));
        txtAddress.setText("Address: " + getIntent().getStringExtra("address"));
        txtDepartment.setText("Department: " + getIntent().getStringExtra("department"));
        txtPosition.setText("Position: " + getIntent().getStringExtra("position"));
        txtHireDate.setText("Hire Date: " + getIntent().getStringExtra("hire_date"));
    }
}