package com.example.attendance;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class EditEmployeeActivity extends AppCompatActivity {

    EditText edtEmployeeCode, edtFullName, edtDepartment, edtPosition;
    Button btnUpdate;

    String URL = "http://10.0.2.2/update_employee.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_employee);

        edtEmployeeCode = findViewById(R.id.edtEmployeeCode);
        edtFullName = findViewById(R.id.edtFullName);
        edtDepartment = findViewById(R.id.edtDepartment);
        edtPosition = findViewById(R.id.edtPosition);
        btnUpdate = findViewById(R.id.btnUpdate);

        String code = getIntent().getStringExtra("employee_code");
        String name = getIntent().getStringExtra("full_name");
        String department = getIntent().getStringExtra("department");
        String position = getIntent().getStringExtra("position");

        edtEmployeeCode.setText(code);
        edtFullName.setText(name);
        edtDepartment.setText(department);
        edtPosition.setText(position);

        btnUpdate.setOnClickListener(v -> updateEmployee());
    }

    private void updateEmployee(){

        String employee_code = edtEmployeeCode.getText().toString();
        String full_name = edtFullName.getText().toString();
        String department = edtDepartment.getText().toString();
        String position = edtPosition.getText().toString();

        StringRequest request = new StringRequest(Request.Method.POST, URL,
                response -> Toast.makeText(this,"Employee Updated",Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(this,"Update Failed",Toast.LENGTH_SHORT).show()
        ){

            @Override
            protected Map<String,String> getParams(){

                Map<String,String> params = new HashMap<>();

                params.put("employee_code",employee_code);
                params.put("full_name",full_name);
                params.put("department",department);
                params.put("position",position);

                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}