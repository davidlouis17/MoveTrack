<?php
require_once "config.php";

$action = $_GET["action"] ?? "";

switch ($action) {
    case "login":
        $username = trim($_POST["username"] ?? "");
        $password = trim($_POST["password"] ?? "");
        $stmt = $pdo->prepare("SELECT * FROM users WHERE username = ? AND password = ? LIMIT 1");
        $stmt->execute([$username, $password]);
        if ($stmt->fetch()) {
            echo json_encode(["status" => "success", "message" => "Login berhasil"]);
        } else {
            echo json_encode(["status" => "error", "message" => "Username atau password salah"]);
        }
        break;

    case "list":
        $stmt = $pdo->query("SELECT * FROM activities ORDER BY id DESC");
        echo json_encode(["status" => "success", "data" => $stmt->fetchAll()]);
        break;

    case "detail":
        $id = intval($_GET["id"] ?? 0);
        $stmt = $pdo->prepare("SELECT * FROM activities WHERE id = ? LIMIT 1");
        $stmt->execute([$id]);
        echo json_encode(["status" => "success", "data" => $stmt->fetch() ?: null]);
        break;

    case "create":
        $stmt = $pdo->prepare("INSERT INTO activities (title, category, duration_minutes, calories, activity_date, notes) VALUES (?, ?, ?, ?, ?, ?)");
        $stmt->execute([
            $_POST["title"] ?? "",
            $_POST["category"] ?? "Walking",
            intval($_POST["duration_minutes"] ?? 0),
            intval($_POST["calories"] ?? 0),
            $_POST["activity_date"] ?? date("Y-m-d"),
            $_POST["notes"] ?? ""
        ]);
        echo json_encode(["status" => "success", "message" => "Aktivitas ditambahkan"]);
        break;

    case "update":
        $stmt = $pdo->prepare("UPDATE activities SET title=?, category=?, duration_minutes=?, calories=?, activity_date=?, notes=? WHERE id=?");
        $stmt->execute([
            $_POST["title"] ?? "",
            $_POST["category"] ?? "Walking",
            intval($_POST["duration_minutes"] ?? 0),
            intval($_POST["calories"] ?? 0),
            $_POST["activity_date"] ?? date("Y-m-d"),
            $_POST["notes"] ?? "",
            intval($_POST["id"] ?? 0)
        ]);
        echo json_encode(["status" => "success", "message" => "Aktivitas diperbarui"]);
        break;

    case "delete":
        $stmt = $pdo->prepare("DELETE FROM activities WHERE id = ?");
        $stmt->execute([intval($_POST["id"] ?? 0)]);
        echo json_encode(["status" => "success", "message" => "Aktivitas dihapus"]);
        break;

    default:
        echo json_encode(["status" => "error", "message" => "Action tidak dikenal"]);
}
