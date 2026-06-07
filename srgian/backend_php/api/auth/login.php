<?php
// api/auth/login.php
require_once '../../config.php';

$data = json_decode(file_get_contents("php://input"));

if (!empty($data->email) && !empty($data->password)) {
    $query = "SELECT id, email, password, name, role FROM users WHERE email = :email";
    $stmt = $conn->prepare($query);
    $stmt->bindParam(":email", $data->email);
    $stmt->execute();

    if ($stmt->rowCount() > 0) {
        $row = $stmt->fetch(PDO::FETCH_ASSOC);
        if (password_verify($data->password, $row['password']) || $data->password === $row['password']) {
            // Also check for plain text match to support our hardcoded dummy users
            echo json_encode(array(
                "success" => true,
                "user" => array(
                    "id" => $row['id'],
                    "email" => $row['email'],
                    "name" => $row['name'],
                    "role" => $row['role']
                )
            ));
        }
        else {
            echo json_encode(array("success" => false, "message" => "Invalid credentials."));
        }
    }
    else {
        echo json_encode(array("success" => false, "message" => "User not found."));
    }
}
else {
    echo json_encode(array("success" => false, "message" => "Incomplete data."));
}
?>
