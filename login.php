<?php

$host = "localhost";
$user = "root";
$pass = "";
$db = "face_attendance_system";

$conn = new mysqli($host, $user, $pass, $db);

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

$username = $_POST['username'];
$password = $_POST['password'];

$sql = "SELECT * FROM users WHERE username='$username' AND password='$password'";
$result = $conn->query($sql);

$response = array();

if ($result->num_rows > 0) {

    $row = $result->fetch_assoc();

    $response["status"] = "success";
    $response["role"] = $row["role"];

} else {

    $response["status"] = "fail";
}

echo json_encode($response);

$conn->close();

?>