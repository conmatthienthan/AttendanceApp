<?php

$conn = new mysqli("localhost", "root", "", "face_attendance_system");

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

// Nhận dữ liệu từ Android
$employee_code = $_POST['employee_code'];
$full_name = $_POST['full_name'];
$leave_type = $_POST['leave_type'];
$start_date = $_POST['start_date'];
$end_date = $_POST['end_date'];
$reason = $_POST['reason'];

// Insert đúng bảng leaves
$sql = "INSERT INTO leaves 
(employee_code, full_name, leave_type, start_date, end_date, reason, status, created_at)
VALUES 
('$employee_code', '$full_name', '$leave_type', '$start_date', '$end_date', '$reason', 'pending', NOW())";

if ($conn->query($sql) === TRUE) {
    echo json_encode(["status" => "success"]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => $conn->error
    ]);
}

$conn->close();
?>