package com.example.attendance;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import com.android.volley.*;
import com.android.volley.toolbox.*;

import org.json.*;

import java.util.*;

public class LeaveApprovalActivity extends AppCompatActivity {

    RecyclerView recycler;
    LeaveAdapter adapter;
    List<Leave> leaveList=new ArrayList<>();

    String URL="http://10.0.2.2/get_leave_requests.php";

    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leave_approval);

        recycler=findViewById(R.id.recyclerLeaves);

        adapter=new LeaveAdapter(this,leaveList);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        loadLeaves();
    }

    private void loadLeaves(){

        StringRequest request=new StringRequest(Request.Method.GET,URL,
                response->{

                    try{

                        JSONArray array=new JSONArray(response);

                        leaveList.clear();

                        for(int i=0;i<array.length();i++){

                            JSONObject obj=array.getJSONObject(i);

                            Leave leave=new Leave(
                                    obj.getString("id"),
                                    obj.getString("employee_code"),
                                    obj.getString("leave_type"),
                                    obj.getString("start_date"),
                                    obj.getString("end_date"),
                                    obj.getString("reason"),
                                    obj.getString("status")
                            );

                            leaveList.add(leave);
                        }

                        adapter.notifyDataSetChanged();

                    }catch(Exception e){}
                },error->{});

        Volley.newRequestQueue(this).add(request);
    }

}