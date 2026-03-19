package com.example.attendance;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {

    Context context;
    List<Employee> employeeList;

    String DELETE_URL = "http://10.0.2.2/delete_employee.php";

    public EmployeeAdapter(Context context, List<Employee> employeeList) {
        this.context = context;
        this.employeeList = employeeList;
    }

    @Override
    public EmployeeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_employee,parent,false);
        return new EmployeeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(EmployeeViewHolder holder, int position) {

        Employee emp = employeeList.get(position);

        holder.txtName.setText(emp.full_name);
        holder.txtDepartment.setText(emp.department);
        holder.txtPosition.setText(emp.position);
        holder.txtPhone.setText(emp.phone);

        // CLICK → EMPLOYEE DETAIL
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, EmployeeDetailActivity.class);

            intent.putExtra("employee_code",emp.employee_code);
            intent.putExtra("full_name",emp.full_name);
            intent.putExtra("gender",emp.gender);
            intent.putExtra("dob",emp.date_of_birth);
            intent.putExtra("phone",emp.phone);
            intent.putExtra("email",emp.email);
            intent.putExtra("address",emp.address);
            intent.putExtra("department",emp.department);
            intent.putExtra("position",emp.position);
            intent.putExtra("hire_date",emp.hire_date);

            context.startActivity(intent);

        });

        // EDIT EMPLOYEE
        holder.btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(context, EditEmployeeActivity.class);

            intent.putExtra("employee_code",emp.employee_code);
            intent.putExtra("full_name",emp.full_name);
            intent.putExtra("department",emp.department);
            intent.putExtra("position",emp.position);

            context.startActivity(intent);

        });

        // DELETE EMPLOYEE
        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Delete Employee")
                    .setMessage("Are you sure you want to delete this employee?")
                    .setPositiveButton("Delete",(dialog, which) -> deleteEmployee(emp.employee_code,position))
                    .setNegativeButton("Cancel",null)
                    .show();

        });

    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    public class EmployeeViewHolder extends RecyclerView.ViewHolder {

        TextView txtName,txtDepartment,txtPosition,txtPhone;
        ImageButton btnEdit,btnDelete;

        public EmployeeViewHolder(View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtDepartment = itemView.findViewById(R.id.txtDepartment);
            txtPosition = itemView.findViewById(R.id.txtPosition);
            txtPhone = itemView.findViewById(R.id.txtPhone);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    private void deleteEmployee(String employee_code,int position){

        StringRequest request = new StringRequest(Request.Method.POST, DELETE_URL,
                response -> {

                    employeeList.remove(position);
                    notifyItemRemoved(position);

                    Toast.makeText(context,"Employee Deleted",Toast.LENGTH_SHORT).show();

                },
                error -> Toast.makeText(context,"Delete Failed",Toast.LENGTH_SHORT).show()
        ){

            @Override
            protected Map<String,String> getParams(){

                Map<String,String> params = new HashMap<>();
                params.put("employee_code",employee_code);

                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(request);

    }

}