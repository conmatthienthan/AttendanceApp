<?php

$conn = new mysqli("localhost","root","","face_attendance_system");

if ($conn->connect_error) {
    die(json_encode([
        "status"=>"error",
        "message"=>$conn->connect_error
    ]));
}

// ==========================
// 🔥 TẠO employee_code
// ==========================
$sql = "SELECT employee_code FROM employees ORDER BY id DESC LIMIT 1";
$result = $conn->query($sql);

if ($result && $result->num_rows > 0) {
    $row = $result->fetch_assoc();
    $number = intval(substr($row['employee_code'], 2));
    $number++;
    $newCode = "NV" . str_pad($number, 2, "0", STR_PAD_LEFT);
} else {
    $newCode = "NV01";
}

// ==========================
// 🔥 NHẬN DATA
// ==========================
$full_name = $_POST['full_name'] ?? '';
$gender = $_POST['gender'] ?? '';
$date_of_birth = $_POST['date_of_birth'] ?? '';
$phone = $_POST['phone'] ?? '';
$email = $_POST['email'] ?? '';
$address = $_POST['address'] ?? '';
$department = $_POST['department'] ?? '';
$position = $_POST['position'] ?? '';
$hire_date = $_POST['hire_date'] ?? '';

// ==========================
// ❗ CHECK DỮ LIỆU
// ==========================
if ($full_name == '' || $email == '') {
    echo json_encode([
        "status"=>"error",
        "message"=>"Thiếu full_name hoặc email"
    ]);
    exit();
}

// ==========================
// 🔥 CHECK EMAIL TRÙNG
// ==========================
$checkEmail = $conn->query("SELECT * FROM users WHERE username='$email'");
if ($checkEmail && $checkEmail->num_rows > 0) {
    echo json_encode([
        "status"=>"error",
        "message"=>"Email đã tồn tại"
    ]);
    exit();
}

// ==========================
// 🔥 INSERT EMPLOYEE
// ==========================
$sqlEmp = "INSERT INTO employees 
(employee_code, full_name, gender, date_of_birth, phone, email, address, department, position, hire_date)
VALUES 
('$newCode', '$full_name', '$gender', '$date_of_birth', '$phone', '$email', '$address', '$department', '$position', '$hire_date')";

if ($conn->query($sqlEmp) === TRUE) {

    // ==========================
    // 🔥 TẠO USER (EMAIL LOGIN)
    // ==========================
    $username = $email;
    $password = "123456";

    $sqlUser = "INSERT INTO users (username, password, role, employee_code)
                VALUES ('$username','$password','employee','$newCode')";

    if ($conn->query($sqlUser) === TRUE) {

        echo json_encode([
            "status"=>"success",
            "employee_code"=>$newCode,
            "username"=>$username,
            "password"=>$password
        ]);

    } else {
        echo json_encode([
            "status"=>"error_user",
            "message"=>$conn->error
        ]);
    }

} else {
    echo json_encode([
        "status"=>"error_employee",
        "message"=>$conn->error
    ]);
}

$conn->close();
?>