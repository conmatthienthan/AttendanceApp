package com.example.attendance;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.*;
import com.android.volley.toolbox.*;

import java.util.*;

public class LeaveRequestActivity extends AppCompatActivity {

    Spinner spLeaveType;
    EditText edtStartDate, edtEndDate, edtReason;
    Button btnSubmit;

    String URL = "http://10.0.2.2/add_leave.php";

    // 🔥 Biến lưu user
    String employeeCode, fullName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leave_request);

        spLeaveType = findViewById(R.id.spLeaveType);
        edtStartDate = findViewById(R.id.edtStartDate);
        edtEndDate = findViewById(R.id.edtEndDate);
        edtReason = findViewById(R.id.edtReason);
        btnSubmit = findViewById(R.id.btnSubmit);

        // 🔥 Lấy user từ SharedPreferences
        SharedPreferences prefs = getSharedPreferences("USER", MODE_PRIVATE);
        employeeCode = prefs.getString("employee_code", "");
        fullName = prefs.getString("full_name", "");

        Log.d("USER_INFO", employeeCode + " - " + fullName);

        // Spinner
        String[] types = {"Annual Leave", "Sick Leave", "Unpaid Leave"};
        ArrayAdapter adapter = new ArrayAdapter(this,
                android.R.layout.simple_spinner_dropdown_item, types);
        spLeaveType.setAdapter(adapter);

        // Date picker
        edtStartDate.setOnClickListener(v -> showDatePicker(edtStartDate));
        edtEndDate.setOnClickListener(v -> showDatePicker(edtEndDate));

        // Submit
        btnSubmit.setOnClickListener(v -> submitLeave());
    }

    private void showDatePicker(EditText edt) {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, day) -> {

                    month = month + 1;
                    String date = year + "-" + month + "-" + day;

                    edt.setText(date);

                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));

        dialog.show();
    }

    private void submitLeave() {

        // 🔥 Check dữ liệu trước khi gửi
        if (edtStartDate.getText().toString().isEmpty() ||
                edtEndDate.getText().toString().isEmpty() ||
                edtReason.getText().toString().isEmpty()) {

            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request = new StringRequest(Request.Method.POST, URL,
                response -> {

                    Log.d("API_RESPONSE", response);
                    Toast.makeText(this, "Gửi đơn thành công", Toast.LENGTH_SHORT).show();
                    finish();

                },
                error -> {

                    Log.e("API_ERROR", error.toString());
                    Toast.makeText(this, "Lỗi server", Toast.LENGTH_SHORT).show();

                }) {

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();

                params.put("employee_code", employeeCode);
                params.put("full_name", fullName);
                params.put("leave_type", spLeaveType.getSelectedItem().toString());
                params.put("start_date", edtStartDate.getText().toString());
                params.put("end_date", edtEndDate.getText().toString());
                params.put("reason", edtReason.getText().toString());

                Log.d("PARAMS", params.toString());

                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}