package com.example.attendance;

public class Leave {

    String id;
    String employee_code;
    String leave_type;
    String start_date;
    String end_date;
    String reason;
    String status;

    public Leave(String id,String employee_code,String leave_type,String start_date,String end_date,String reason,String status){

        this.id=id;
        this.employee_code=employee_code;
        this.leave_type=leave_type;
        this.start_date=start_date;
        this.end_date=end_date;
        this.reason=reason;
        this.status=status;

    }

}