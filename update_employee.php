<?php

$conn = new mysqli("localhost","root","","face_attendance_system");

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

$employee_code = $_POST['employee_code'];
$full_name = $_POST['full_name'];
$department = $_POST['department'];
$position = $_POST['position'];

$sql = "UPDATE employees 
        SET full_name='$full_name',
            department='$department',
            position='$position'
        WHERE employee_code='$employee_code'";

if ($conn->query($sql) === TRUE) {
    echo json_encode(["status"=>"success"]);
} else {
    echo json_encode(["status"=>"error","message"=>$conn->error]);
}

$conn->close();

?>