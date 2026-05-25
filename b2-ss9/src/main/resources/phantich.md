# Phân loại Log Levels cho chức năng mã giảm giá

Theo quy tắc nghiệp vụ đã cho:

- **Trường hợp 1: Áp dụng mã thành công (code = "VIP")**  
  Đây là luồng xử lý bình thường của hệ thống, thể hiện business chạy OK.  
  → Cấp độ log phù hợp: INFO.

- **Trường hợp 2: Người dùng nhập sai mã / mã hết hạn (code = "EXPIRED" hoặc không hợp lệ)**  
  Đây là lỗi do dữ liệu đầu vào từ phía khách hàng, không phải lỗi hệ thống. Vẫn cần ghi nhận để có thể phân tích hành vi người dùng, nhưng không phải “cháy nhà”.  
  → Cấp độ log phù hợp: WARN.

- **Trường hợp 3: Lỗi chết logic / database (ví dụ: mất kết nối DB khi check mã)**  
  Đây là lỗi hệ thống, cần ưu tiên điều tra và sửa gấp vì có thể ảnh hưởng tới nhiều user và doanh thu.  
  → Cấp độ log phù hợp: ERROR.
