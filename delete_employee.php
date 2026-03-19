<?php

$conn = new mysqli("localhost","root","","face_attendance_system");

if($conn->connect_error){
    die("Connection failed");
}

$employee_code = $_POST['employee_code'];

$sql = "DELETE FROM employees WHERE employee_code='$employee_code'";

if($conn->query($sql)){
    echo json_encode(["status"=>"success"]);
}else{
    echo json_encode(["status"=>"error"]);
}

$conn->close();

?>