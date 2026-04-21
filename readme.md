[Client: Trình duyệt]
│
│ (GET) /bai4/products?category=chay&limit=10
▼
[Controller: RestaurantController]
│
├─ Bắt tham số: category = "chay", limit = 10
│
├─ Đóng gói vào ModelMap:
│   - Key "category" : "chay"
│   - Key "limit"    : 10
│   - Key "message"  : "Tìm kiếm thành công"
│
▼
[View Resolver: Trỏ tới thư mục /WEB-INF/views/]
│
▼
[View: productList.jsp]
│
│ Sử dụng ${category}, ${limit}, ${message} để build HTML
▼
[Client: Nhận giao diện trang web hoàn chỉnh]