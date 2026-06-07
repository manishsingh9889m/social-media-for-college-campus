<?php
// api/auth/register.php
require_once '../../config.php';

$data = json_decode(file_get_contents("php://input"));

if (!empty($data->email) && !empty($data->password) && !empty($data->role) && !empty($data->name)) {
    // Check if user already exists
    $check_query = "SELECT id FROM users WHERE email = :email";
    $check_stmt = $conn->prepare($check_query);
    $check_stmt->bindParam(":email", $data->email);
    $check_stmt->execute();

    if ($check_stmt->rowCount() > 0) {
        echo json_encode(array("success" => false, "message" => "Email already registered."));
        exit();
    }

    $query = "INSERT INTO users (id, email, password, name, role, id_number, department) VALUES (:id, :email, :password, :name, :role, :id_number, :department)";
    $stmt = $conn->prepare($query);

    $id = uniqid(); // Generate a unique ID
    $hashed_password = password_hash($data->password, PASSWORD_DEFAULT);

    $stmt->bindParam(":id", $id);
    $stmt->bindParam(":email", $data->email);
    $stmt->bindParam(":password", $hashed_password);
    $stmt->bindParam(":name", $data->name);
    $stmt->bindParam(":role", $data->role);

    // Bind new nullable fields if they exist in request payload
    $id_number = !empty($data->id_number) ? $data->id_number : null;
    $department = !empty($data->department) ? $data->department : null;

    $stmt->bindParam(":id_number", $id_number);
    $stmt->bindParam(":department", $department);

    if ($stmt->execute()) {
        echo json_encode(array(
            "success" => true,
            "user" => array(
                "id" => $id,
                "email" => $data->email,
                "name" => $data->name,
                "role" => $data->role,
                "id_number" => $id_number,
                "department" => $department
            )
        ));
    }
    else {
        echo json_encode(array("success" => false, "message" => "Unable to register user."));
    }
}
else {
    echo json_encode(array("success" => false, "message" => "Incomplete data."));
}
?>
