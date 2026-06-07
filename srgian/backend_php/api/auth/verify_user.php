<?php
// api/auth/verify_user.php
require_once '../../config.php';

$data = json_decode(file_get_contents("php://input"));

if (!empty($data->id_number) && !empty($data->email)) {
    $query = "SELECT * FROM authorised_directory WHERE id_number = :id_number AND email = :email";
    $stmt = $conn->prepare($query);

    $stmt->bindParam(":id_number", $data->id_number);
    $stmt->bindParam(":email", $data->email);
    $stmt->execute();

    if ($stmt->rowCount() > 0) {
        echo json_encode(array("success" => true));
    }
    else {
        echo json_encode(array("success" => false, "message" => "User not authorized by college. Credentials mismatch."));
    }
}
else {
    echo json_encode(array("success" => false, "message" => "Incomplete data."));
}
?>
