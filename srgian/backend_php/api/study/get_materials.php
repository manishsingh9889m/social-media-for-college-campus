<?php
// api/study/get_materials.php
require_once '../../config.php';

$subject = isset($_GET['subject']) ? $_GET['subject'] : null;

if ($subject && $subject !== "null") {
    $query = "SELECT m.*, u.name as uploader_name 
              FROM materials m 
              JOIN users u ON m.uploader_id = u.id 
              WHERE m.subject = :subject 
              ORDER BY m.created_at DESC";
    $stmt = $conn->prepare($query);
    $stmt->bindParam(":subject", $subject);
}
else {
    $query = "SELECT m.*, u.name as uploader_name 
              FROM materials m 
              JOIN users u ON m.uploader_id = u.id 
              ORDER BY m.created_at DESC";
    $stmt = $conn->prepare($query);
}

$stmt->execute();

$materials_arr = array();

while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
    $material_item = array(
        "id" => $row['id'],
        "uploaderId" => $row['uploader_id'],
        "uploaderName" => $row['uploader_name'],
        "title" => $row['title'],
        "description" => $row['description'],
        "fileUrl" => $row['file_url'],
        "subject" => $row['subject'],
        "type" => $row['type'],
        "createdAt" => $row['created_at']
    );
    array_push($materials_arr, $material_item);
}

echo json_encode(array("success" => true, "data" => $materials_arr));
?>
