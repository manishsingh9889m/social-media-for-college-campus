<?php
// api/feed/create_post.php
require_once '../../config.php';

// In a real app we'd verify auth token here and get real user_id
// For testing purposes, we'll accept it via POST or default to 'user1' if missing
$userId = isset($_POST['userId']) ? $_POST['userId'] : 'user1';

$content = isset($_POST['content']) ? $_POST['content'] : '';
$taggedUsersStr = isset($_POST['taggedUsers']) ? $_POST['taggedUsers'] : '';
$postId = uniqid('post_');
$mediaUrl = null;
$mediaType = 'image';

if (empty($content) && empty($_FILES["media"])) {
    echo json_encode(array("success" => false, "message" => "Post cannot be completely empty."));
    exit();
}

// Handle file upload if present
if (isset($_FILES["media"]) && $_FILES["media"]["error"] == 0) {
    $targetDir = "../../uploads/posts/";
    if (!file_exists($targetDir)) {
        mkdir($targetDir, 0777, true);
    }

    $fileInfo = pathinfo($_FILES["media"]["name"]);
    $ext = strtolower($fileInfo['extension']);
    $fileName = $postId . "_" . time() . "." . $ext;
    $targetPath = $targetDir . $fileName;

    // Check if image or video
    $videoExtensions = array("mp4", "webm", "ogg", "mov");
    if (in_array($ext, $videoExtensions)) {
        $mediaType = 'video';
    }
    else {
        $mediaType = 'image';
    }

    if (move_uploaded_file($_FILES["media"]["tmp_name"], $targetPath)) {
        // We return the path relative to the root server folder for accessibility
        // So Android will load it via: http://10.0.2.2/backend_php/uploads/posts/filename.ext
        $mediaUrl = "http://10.0.2.2/backend_php/uploads/posts/" . $fileName;
    }
}

try {
    // Insert the post
    $conn->beginTransaction();

    $sql = "INSERT INTO posts (id, user_id, content, image_url, media_type) VALUES (:id, :user_id, :content, :image_url, :media_type)";
    $stmt = $conn->prepare($sql);
    $stmt->bindParam(":id", $postId);
    $stmt->bindParam(":user_id", $userId);
    $stmt->bindParam(":content", $content);
    $stmt->bindParam(":image_url", $mediaUrl);
    $stmt->bindParam(":media_type", $mediaType);
    $stmt->execute();

    // Process tags. Expected format: comma separated list of user IDs (e.g., "teacher1,user2")
    if (!empty($taggedUsersStr)) {
        $tags = explode(",", $taggedUsersStr);
        $tagSql = "INSERT INTO post_tags (post_id, tagged_user_id) VALUES (:post_id, :tagged_user_id)";
        $tagStmt = $conn->prepare($tagSql);

        foreach ($tags as $tagId) {
            $tagId = trim($tagId);
            if (!empty($tagId)) {
                $tagStmt->bindParam(":post_id", $postId);
                $tagStmt->bindParam(":tagged_user_id", $tagId);
                $tagStmt->execute();
            }
        }
    }

    $conn->commit();
    echo json_encode(array("success" => true, "message" => "Post created successfully."));


}
catch (Exception $e) {
    $conn->rollBack();
    echo json_encode(array("success" => false, "message" => "Failed to save post: " . $e->getMessage()));
}
?>
