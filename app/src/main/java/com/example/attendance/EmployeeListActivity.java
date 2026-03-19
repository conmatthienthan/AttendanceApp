package com.example.attendance;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class EmployeeListActivity extends AppCompatActivity {

    RecyclerView recyclerEmployees;
    EmployeeAdapter adapter;
    List<Employee> employeeList;

    FloatingActionButton fabAddEmployee;

    String URL = "http://10.0.2.2/get_employees.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_list);

        recyclerEmployees = findViewById(R.id.recyclerEmployees);
        fabAddEmployee = findViewById(R.id.fabAddEmployee);

        employeeList = new ArrayList<>();
        adapter = new EmployeeAdapter(this, employeeList);

        recyclerEmployees.setLayoutManager(new LinearLayoutManager(this));
        recyclerEmployees.setAdapter(adapter);

        // load lần đầu
        loadEmployees();

        fabAddEmployee.setOnClickListener(v -> {

            Intent intent = new Intent(EmployeeListActivity.this, AddEmployeeActivity.class);
            startActivity(intent);

        });
    }

    // reload khi quay lại từ Add hoặc Edit
    @Override
    protected void onResume() {
        super.onResume();
        loadEmployees();
    }

    private void loadEmployees(){

        StringRequest request = new StringRequest(Request.Method.GET, URL,
                response -> {

                    try {

                        JSONArray array;

                        // hỗ trợ cả 2 dạng JSON
                        if(response.trim().startsWith("{")){
                            JSONObject object = new JSONObject(response);
                            array = object.getJSONArray("data");
                        }else{
                            array = new JSONArray(response);
                        }

                        employeeList.clear();

                        for(int i=0;i<array.length();i++){

                            JSONObject obj = array.getJSONObject(i);

                            Employee emp = new Employee(
                                    obj.getString("employee_code"),
                                    obj.getString("full_name"),
                                    obj.getString("gender"),
                                    obj.getString("date_of_birth"),
                                    obj.getString("phone"),
                                    obj.getString("email"),
                                    obj.getString("address"),
                                    obj.getString("department"),
                                    obj.getString("position"),
                                    obj.getString("hire_date")
                            );

                            employeeList.add(emp);
                        }

                        adapter.notifyDataSetChanged();

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this,"JSON Parse Error",Toast.LENGTH_LONG).show();
                    }

                },
                error -> Toast.makeText(this,"Server Connection Error",Toast.LENGTH_LONG).show()
        );

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}