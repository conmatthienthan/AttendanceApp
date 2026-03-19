<?php

$conn=new mysqli("localhost","root","","face_attendance_system");

$employee_code=$_POST['employee_code'];
$leave_type=$_POST['leave_type'];
$start_date=$_POST['start_date'];
$end_date=$_POST['end_date'];
$reason=$_POST['reason'];

$sql="INSERT INTO leave_requests(employee_code,leave_type,start_date,end_date,reason)
VALUES('$employee_code','$leave_type','$start_date','$end_date','$reason')";

if($conn->query($sql)){
 echo "success";
}else{
 echo "error";
}

$conn->close();
?>