<?php
// api/chat/get_messages.php
require_once '../../config.php';

// In a real app, you would pass the current user's ID as well, 
// and filter messages between current user and peerId
$peerId = isset($_GET['peerId']) ? $_GET['peerId'] : null;

$query = "SELECT * FROM messages ORDER BY created_at ASC";
$stmt = $conn->prepare($query);
$stmt->execute();

$messages_arr = array();

while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
    $message_item = array(
        "id" => $row['id'],
        "senderId" => $row['sender_id'],
        "receiverId" => $row['receiver_id'],
        "content" => $row['content'],
        "isMine" => ($row['sender_id'] === 'me') ? true : false,
        "timestamp" => $row['created_at'],
        "isRead" => (bool)$row['is_read']
    );
    array_push($messages_arr, $message_item);
}

echo json_encode(array("success" => true, "data" => $messages_arr));
?>
