1. Cấu trúc đối tượng Dish
   id: Long          // Mã món ăn
   name: String      // Tên món
   price: double     // Giá tiền
   isAvailable: boolean // Trạng thái (true = còn hàng, false = hết hàng)

Ý nghĩa:

isAvailable = true → hiển thị "Còn hàng"
isAvailable = false → hiển thị "Hết hàng" (màu đỏ)
2. Sơ đồ Input / Output
   [Client Request]
   |
   v
   GET /bai2/dishes
   |
   v
   DishController
   |
   v
   DishService.getAllDishes()
   |
   v
   List<Dish>
   |
   v
   Model (key: "dishes")
   |
   v
   Thymeleaf View (dish-list.html)
   |
   v
   HTML trả về cho người dùng
3. Xử lý trường hợp dữ liệu rỗng
   Trường hợp	Cách xử lý
   dishes == null	Hiển thị thông báo
   dishes.isEmpty()	Hiển thị thông báo

Nội dung hiển thị:

Hiện tại nhà hàng đang cập nhật thực đơn, vui lòng quay lại sau