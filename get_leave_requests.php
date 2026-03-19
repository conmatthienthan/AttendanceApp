<?php

$conn=new mysqli("localhost","root","","face_attendance_system");

$sql="SELECT * FROM leave_requests ORDER BY id DESC";

$result=$conn->query($sql);

$data=array();

while($row=$result->fetch_assoc()){
$data[]=$row;
}

echo json_encode($data);

$conn->close();
?>