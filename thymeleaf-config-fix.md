Các lỗi sai trong cấu hình ban đầu
Lỗi 1: Sai prefix
resolver.setPrefix("/WEB-INF/views");
Đây là thư mục dành cho JSP, không phải Thymeleaf.
Theo chuẩn Thymeleaf:
Phải dùng: /WEB-INF/templates/
Lỗi 2: Sai suffix
resolver.setSuffix(".jsp");
Thymeleaf sử dụng file .html, không phải .jsp
Việc để .jsp sẽ khiến Thymeleaf không render được view → lỗi 500
Lỗi 3
Thiếu cấu hình TemplateEngine
Thiếu cấu hình ViewResolver cho Thymeleaf

Nếu chỉ có TemplateResolver thì hệ thống không hoạt động đầy đủ