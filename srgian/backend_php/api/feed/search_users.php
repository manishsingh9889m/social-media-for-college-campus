<?php
// api/feed/search_users.php
require_once '../../config.php';

$query = isset($_GET['query']) ? $_GET['query'] : '';

if (strlen($query) >= 1) {
    // Search for users matching name or role loosely
    $sql = "SELECT id, name, role FROM users WHERE name LIKE :query LIMIT 10";
    $stmt = $conn->prepare($sql);

    $searchTerm = "%" . $query . "%";
    $stmt->bindParam(":query", $searchTerm);
    $stmt->execute();

    $users_arr = array();
    while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
        array_push($users_arr, array(
            "id" => $row['id'],
            "name" => $row['name'],
            "role" => $row['role'],
            "avatarUrl" => "https://i.pravatar.cc/150?u=" . $row['id']
        ));
    }

    echo json_encode(array("success" => true, "data" => $users_arr));
}
else {
    echo json_encode(array("success" => true, "data" => array()));
}
?>
