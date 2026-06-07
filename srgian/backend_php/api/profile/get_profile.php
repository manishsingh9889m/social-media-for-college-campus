<?php
// api/profile/get_profile.php
require_once '../../config.php';

$userId = isset($_GET['userId']) ? $_GET['userId'] : 'user1';

$sql = "SELECT id, name, email, role, avatar_url as avatarUrl, bio, department, roll_number as rollNumber, followers_count as followersCount, following_count as followingCount FROM users WHERE id = :userId";
$stmt = $conn->prepare($sql);
$stmt->bindParam(':userId', $userId);
$stmt->execute();

if ($stmt->rowCount() > 0) {
    $user = $stmt->fetch(PDO::FETCH_ASSOC);

    // Make sure we have a fallback avatar if none exists
    if (empty($user['avatarUrl'])) {
        $user['avatarUrl'] = "https://i.pravatar.cc/150?u=" . $user['id'];
    }

    echo json_encode(array("success" => true, "data" => $user));
}
else {
    echo json_encode(array("success" => false, "message" => "User not found"));
}
?>
