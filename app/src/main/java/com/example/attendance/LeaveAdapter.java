package com.example.attendance;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LeaveAdapter extends RecyclerView.Adapter<LeaveAdapter.MyViewHolder>{

    Context context;
    List<Leave> list;

    public LeaveAdapter(Context context,List<Leave> list){

        this.context=context;
        this.list=list;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{

        TextView txtEmployee,txtDate,txtStatus;
        Button btnApprove,btnReject;

        public MyViewHolder(View itemView){

            super(itemView);

            txtEmployee=itemView.findViewById(R.id.txtEmployee);
            txtDate=itemView.findViewById(R.id.txtDate);
            txtStatus=itemView.findViewById(R.id.txtStatus);

            btnApprove=itemView.findViewById(R.id.btnApprove);
            btnReject=itemView.findViewById(R.id.btnReject);
        }
    }

    public MyViewHolder onCreateViewHolder(ViewGroup parent,int viewType){

        View view=LayoutInflater.from(context).inflate(R.layout.item_leave,parent,false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        Leave leave = list.get(position);

        holder.txtEmployee.setText(leave.employee_code);
        holder.txtDate.setText(leave.start_date + " → " + leave.end_date);
        holder.txtStatus.setText(leave.status);

        // ✅ ĐỔI MÀU THEO STATUS
        if (leave.status.equalsIgnoreCase("Pending")) {

            holder.txtStatus.setText("PENDING");
            holder.txtStatus.setTextColor(0xFF92400E);
            holder.txtStatus.setBackgroundColor(0xFFFEF3C7);

        } else if (leave.status.equalsIgnoreCase("Approved")) {

            holder.txtStatus.setText("APPROVED");
            holder.txtStatus.setTextColor(0xFF065F46);
            holder.txtStatus.setBackgroundColor(0xFFD1FAE5);

        } else {

            holder.txtStatus.setText("REJECTED");
            holder.txtStatus.setTextColor(0xFF7F1D1D);
            holder.txtStatus.setBackgroundColor(0xFFFEE2E2);
        }

    }

    public int getItemCount(){
        return list.size();
    }

}