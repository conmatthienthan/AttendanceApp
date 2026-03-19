package com.example.attendance;

public class Employee {

    public String employee_code;
    public String full_name;
    public String gender;
    public String date_of_birth;
    public String phone;
    public String email;
    public String address;
    public String department;
    public String position;
    public String hire_date;

    public Employee(String employee_code, String full_name, String gender,
                    String date_of_birth, String phone, String email,
                    String address, String department, String position,
                    String hire_date) {

        this.employee_code = employee_code;
        this.full_name = full_name;
        this.gender = gender;
        this.date_of_birth = date_of_birth;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.department = department;
        this.position = position;
        this.hire_date = hire_date;
    }
}