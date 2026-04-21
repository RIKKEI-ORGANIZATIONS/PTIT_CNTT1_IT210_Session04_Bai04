<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách món ăn</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            color: #333;
            margin: 40px;
        }
        .container {
            background-color: #ffffff;
            border: 1px solid #dee2e6;
            border-radius: 8px;
            padding: 30px;
            max-width: 600px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.05);
        }
        .header {
            color: #d9534f;
            border-bottom: 2px solid #eee;
            padding-bottom: 10px;
            margin-bottom: 20px;
        }
        .message-box {
            background-color: #dff0d8;
            color: #3c763d;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
            font-weight: bold;
        }
        .data-list {
            list-style-type: none;
            padding: 0;
        }
        .data-list li {
            padding: 10px 0;
            border-bottom: 1px dashed #ccc;
        }
        .data-list li span {
            font-weight: bold;
            color: #0275d8;
        }
    </style>
</head>
<body>

<div class="container">
    <h2 class="header">Kết quả truy vấn sản phẩm</h2>

    <div class="message-box">
        Trạng thái: ${message}
    </div>

    <ul class="data-list">
        <li>Danh mục đang chọn: <span>${category}</span></li>
        <li>Số lượng hiển thị tối đa: <span>${limit} món</span></li>
    </ul>
</div>

</body>
</html>