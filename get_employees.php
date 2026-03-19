<?php

header("Content-Type: application/json; charset=UTF-8");

$conn = new mysqli("localhost","root","","face_attendance_system");

if ($conn->connect_error) {
    echo json_encode([
        "status"=>"error",
        "message"=>"Database connection failed"
    ]);
    exit();
}

$conn->set_charset("utf8");

$sql = "SELECT 
id,
employee_code,
full_name,
gender,
date_of_birth,
phone,
email,
address,
department,
position,
hire_date
FROM employees
ORDER BY id DESC";

$result = $conn->query($sql);

$data = array();

if ($result) {
    while ($row = $result->fetch_assoc()) {
        $data[] = $row;
    }
}

echo json_encode([
    "status"=>"success",
    "data"=>$data
], JSON_UNESCAPED_UNICODE);

$conn->close();

?>