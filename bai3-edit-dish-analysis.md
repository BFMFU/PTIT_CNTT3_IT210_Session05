1. 🔄 Luồng dữ liệu (Data Flow)
   [View A: dish-list.html]
   |
   | (Click "Chỉnh sửa" với ID)
   v
   GET /bai3/edit/{id}
   |
   v
   AdminDishController
   |
   |-- nhận id
   |-- gọi AdminDishService.findById(id)
   |
   |--- nếu tồn tại ---> addAttribute("dish")
   |                      return "edit-dish"
   |
   |--- nếu không ---> redirect:/bai2/dishes
   |                  + errorMessage
   v
   [View B: edit-dish.html]
   |
   v
   Form hiển thị dữ liệu cũ (Data Binding)
   2. Các biểu thức Thymeleaf sử dụng
            Mục đích	Biểu thức
      Binding object	th:object="${dish}"
      Binding field	    th:field="*{name}", *{price}
      URL động	        @{/bai3/edit/{id}(id=${dish.id})}
      Literal URL	    `@{
3. Xử lý bẫy dữ liệu (ID không tồn tại)

Nếu user nhập URL kiểu:

/bai3/edit/999

Hệ thống phải:

KHÔNG crash
Redirect về /bai2/dishes
Hiển thị:
Không tìm thấy món ăn yêu cầu!