package com.example.attendance;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    // URL server XAMPP
    String LOGIN_URL = "http://10.0.2.2/login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {

        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // kiểm tra rỗng
        if(TextUtils.isEmpty(username) || TextUtils.isEmpty(password)){
            Toast.makeText(this,"Vui lòng nhập đầy đủ thông tin",Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request = new StringRequest(Request.Method.POST, LOGIN_URL,
                response -> {

                    try {

                        Log.d("SERVER_RESPONSE", response);

                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if(status.equals("success")){

                            String role = jsonObject.getString("role");

                            if(role.equals("admin")){

                                Intent intent = new Intent(LoginActivity.this,
                                        AdminDashboardActivity.class);
                                startActivity(intent);

                            }else{

                                Intent intent = new Intent(LoginActivity.this,
                                        EmployeeDashboardActivity.class);
                                startActivity(intent);

                            }

                            finish();

                        }else{

                            Toast.makeText(LoginActivity.this,
                                    "Sai tài khoản hoặc mật khẩu",
                                    Toast.LENGTH_SHORT).show();

                        }

                    }catch(Exception e){
                        e.printStackTrace();
                        Toast.makeText(LoginActivity.this,
                                "Lỗi xử lý dữ liệu",
                                Toast.LENGTH_SHORT).show();
                    }

                }, error -> {

            Log.e("SERVER_ERROR", error.toString());

            Toast.makeText(LoginActivity.this,
                    "Không kết nối được server",
                    Toast.LENGTH_LONG).show();

        }) {

            @Override
            protected Map<String, String> getParams(){

                Map<String,String> params = new HashMap<>();
                params.put("username",username);
                params.put("password",password);

                return params;
            }

        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);

    }
}