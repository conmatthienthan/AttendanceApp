package com.example.attendance;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.*;

public class AddEmployeeActivity extends AppCompatActivity {

    EditText edtEmployeeCode, edtFullName, edtDOB, edtPhone,
            edtEmail, edtAddress, edtHireDate;

    Spinner spGender, spDepartment, spPosition;

    Button btnSaveEmployee;

    String URL = "http://10.0.2.2/add_employee.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_employee);

        edtEmployeeCode = findViewById(R.id.edtEmployeeCode);
        edtFullName = findViewById(R.id.edtFullName);
        edtDOB = findViewById(R.id.edtDOB);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        edtAddress = findViewById(R.id.edtAddress);
        edtHireDate = findViewById(R.id.edtHireDate);

        spGender = findViewById(R.id.spGender);
        spDepartment = findViewById(R.id.spDepartment);
        spPosition = findViewById(R.id.spPosition);

        btnSaveEmployee = findViewById(R.id.btnSaveEmployee);

        setupSpinner();
        setupDatePicker();

        btnSaveEmployee.setOnClickListener(v -> addEmployee());
    }

    private void setupSpinner(){

        String[] gender = {"Male","Female"};
        String[] department = {"IT","HR","Accounting","Marketing"};
        String[] position = {"Manager","Staff","Intern"};

        spGender.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, gender));

        spDepartment.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, department));

        spPosition.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, position));
    }

    private void setupDatePicker(){

        edtDOB.setOnClickListener(v -> showDatePicker(edtDOB));
        edtHireDate.setOnClickListener(v -> showDatePicker(edtHireDate));
    }

    private void showDatePicker(EditText editText){

        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog picker = new DatePickerDialog(this,
                (view, y, m, d) -> {

                    String date = String.format("%04d/%02d/%02d", y, m+1, d);
                    editText.setText(date);

                }, year, month, day);

        picker.show();
    }

    private void addEmployee(){

        String employee_code = edtEmployeeCode.getText().toString();
        String full_name = edtFullName.getText().toString();
        String gender = spGender.getSelectedItem().toString();
        String dob = edtDOB.getText().toString();
        String phone = edtPhone.getText().toString();

        String emailInput = edtEmail.getText().toString();
        String email = emailInput + "@gmail.com";

        String address = edtAddress.getText().toString();
        String department = spDepartment.getSelectedItem().toString();
        String position = spPosition.getSelectedItem().toString();
        String hire_date = edtHireDate.getText().toString();

        StringRequest request = new StringRequest(Request.Method.POST, URL,
                response -> {

                    Toast.makeText(this,"Employee Added",Toast.LENGTH_SHORT).show();
                    finish();

                },
                error -> Toast.makeText(this,"Server Error",Toast.LENGTH_SHORT).show()
        ){

            protected Map<String,String> getParams(){

                Map<String,String> params = new HashMap<>();

                params.put("employee_code",employee_code);
                params.put("full_name",full_name);
                params.put("gender",gender);
                params.put("date_of_birth",dob);
                params.put("phone",phone);
                params.put("email",email);
                params.put("address",address);
                params.put("department",department);
                params.put("position",position);
                params.put("hire_date",hire_date);

                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}