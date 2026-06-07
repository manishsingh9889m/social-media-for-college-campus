<?php
// api/profile/update_profile.php
require_once '../../config.php';

// Assuming basic auth where user1 is the logged-in user, normally we check JWT/session
$userId = isset($_POST['userId']) ? $_POST['userId'] : 'user1';

$name = isset($_POST['name']) ? $_POST['name'] : null;
$bio = isset($_POST['bio']) ? $_POST['bio'] : null;
$department = isset($_POST['department']) ? $_POST['department'] : null;
$rollNumber = isset($_POST['rollNumber']) ? $_POST['rollNumber'] : null;

$avatarUrl = null;

// Handle file upload if present
if (isset($_FILES["avatar"]) && $_FILES["avatar"]["error"] == 0) {
    $targetDir = "../../uploads/avatars/";
    if (!file_exists($targetDir)) {
        mkdir($targetDir, 0777, true);
    }

    $fileInfo = pathinfo($_FILES["avatar"]["name"]);
    $ext = strtolower($fileInfo['extension']);
    $fileName = $userId . "_" . time() . "." . $ext;
    $targetPath = $targetDir . $fileName;

    if (move_uploaded_file($_FILES["avatar"]["tmp_name"], $targetPath)) {
        // Return full URL for android client
        $avatarUrl = "http://10.0.2.2/backend_php/uploads/avatars/" . $fileName;
    }
}

try {
    // Build update query dynamically based on what was provided
    $updateFields = array();
    $params = array(":id" => $userId);

    if ($name !== null) {
        $updateFields[] = "name = :name";
        $params[":name"] = $name;
    }
    if ($bio !== null) {
        $updateFields[] = "bio = :bio";
        $params[":bio"] = $bio;
    }
    if ($department !== null) {
        $updateFields[] = "department = :department";
        $params[":department"] = $department;
    }
    if ($rollNumber !== null) {
        $updateFields[] = "roll_number = :roll_number";
        $params[":roll_number"] = $rollNumber;
    }
    if ($avatarUrl !== null) {
        $updateFields[] = "avatar_url = :avatar_url";
        $params[":avatar_url"] = $avatarUrl;
    }

    if (empty($updateFields)) {
        echo json_encode(array("success" => false, "message" => "No fields to update."));
        exit();
    }

    $updateStr = implode(", ", $updateFields);
    $sql = "UPDATE users SET $updateStr WHERE id = :id";

    $stmt = $conn->prepare($sql);
    $stmt->execute($params);

    if ($stmt->rowCount() > 0 || $avatarUrl !== null) {
        echo json_encode(array("success" => true, "message" => "Profile updated successfully.", "avatarUrl" => $avatarUrl));
    }
    else {
        echo json_encode(array("success" => false, "message" => "Failed to update profile or no changes made."));
    }


}
catch (Exception $e) {
    echo json_encode(array("success" => false, "message" => "Database error: " . $e->getMessage()));
}
?>
