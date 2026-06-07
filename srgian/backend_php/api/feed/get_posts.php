<?php
// api/feed/get_posts.php
require_once '../../config.php';

$query = "SELECT p.*, u.name as user_name, u.role as user_role 
          FROM posts p 
          JOIN users u ON p.user_id = u.id 
          ORDER BY p.created_at DESC";
$stmt = $conn->prepare($query);
$stmt->execute();

$posts_arr = array();

while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
    $post_item = array(
        "id" => $row['id'],
        "userId" => $row['user_id'],
        "content" => $row['content'],
        "imageUrl" => $row['image_url'],
        "createdAt" => $row['created_at'],
        "likesCount" => (int)$row['likes_count'],
        "commentsCount" => (int)$row['comments_count'],
        "userName" => $row['user_name'],
        "userAvatarUrl" => "https://i.pravatar.cc/150?u=" . $row['user_id'], // Dynamic mock avatar
        "userRole" => $row['user_role']
    );
    array_push($posts_arr, $post_item);
}

echo json_encode(array("success" => true, "data" => $posts_arr));
?>
