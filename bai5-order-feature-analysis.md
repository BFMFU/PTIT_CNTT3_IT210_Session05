1. 🏗️ Thiết kế kiến trúc (3-Tier Data Flow)
      [Client]
      |
      v
      GET /bai5/order/{dishId}
      |
      v
      OrderController
      |
      v
      OrderService
      |
      v
      OrderRepository (in-memory)
      |
      v
      Domain Model (Dish / Order)
      |
      v
      Model → View (Thymeleaf)

      Luồng submit:
      
      POST /bai5/order
      |
      v
      OrderController
      |
      v
      OrderService (tính tổng tiền)
      |
      v
      OrderRepository (lưu)
2. Natural Templating
Mục tiêu:
Designer mở file .html → vẫn thấy dữ liệu đẹp (mock)
Server chạy → Thymeleaf override bằng dữ liệu thật
Cách làm
<span th:text="${dish.name}">Phở bò đặc biệt</span>

Ý nghĩa:

Trường hợp	Kết quả
Mở file trực tiếp	Hiển thị: Phở bò đặc biệt (mock)
Chạy server	Hiển thị: ${dish.name}
3. Bảo mật /WEB-INF/
   Tại sao user không truy cập được?

Ví dụ:
http://localhost:8080/WEB-INF/templates/order.html

Kết quả: 404

Lý do:
/WEB-INF/ là thư mục protected của Servlet container
Trình duyệt không truy cập trực tiếp được
Chỉ có:
ViewResolver (server-side) mới được đọc file
Kết luận:

Đây là cơ chế bảo mật mặc định của Java Web

4. ⚠Nguyên tắc "Dumb View"
View KHÔNG được làm:
<!-- SAI -->
<span th:text="${dish.price * quantity}"></span>
Phải làm ở Service:
double total = dish.getPrice() * quantity;
View chỉ hiển thị:
<span th:text="${total}"></span>