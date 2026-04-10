1. So sánh 2 cách tiếp cận
   Tiêu chí	                     (A) Copy Header/Footer	                (B) Layout Dialect (layout:decorate)
   Tái sử dụng	                 Không (lặp code)	                    Cao
   Bảo trì	                     Khó (sửa 1 chỗ → sửa nhiều file)       Dễ (chỉ sửa layout)
   DRY (Don't Repeat Yourself)	 Vi phạm	                            Tuân thủ
   Độ rõ ràng cấu trúc           Phân tán                               Tập trung
   Khả năng mở rộng              Kém	                                Tốt
   Học & setup ban đầu           Dễ	                                    Phức tạp hơn
   Hiệu năng                     Tương đương (ít khác biệt)             Tương đương
2. Kết luận

Cách A:

Phù hợp project nhỏ, demo nhanh

Cách B:

Phù hợp project thực tế, production
Giảm bug + dễ maintain
3. Phân tích kỹ thuật (CÂU QUAN TRỌNG)
   Tại sao phải đăng ký LayoutDialect?
Vì:
layout:decorate, layout:fragment KHÔNG thuộc Thymeleaf core
Nó đến từ thư viện:
thymeleaf-layout-dialect

Nếu không đăng ký:

engine.addDialect(new LayoutDialect());

Kết quả:

Thymeleaf KHÔNG hiểu:
layout:decorate
layout:fragment
→ HTML render sai hoặc lỗi 500
4. Tóm tắt dễ nhớ
   Thành phần	Bắt buộc
   Dependency	thymeleaf-layout-dialect
   Java Config	engine.addDialect(...)
   HTML	xmlns:layout