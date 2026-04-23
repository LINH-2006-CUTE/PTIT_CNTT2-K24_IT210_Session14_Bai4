PHẦN 1: PHÂN TÍCH & ĐỀ XUẤT GIẢI PHÁP1.

* Phân tích I/OĐầu vào (Input):
* Khách hàng nhấn "Checkout", sản phẩm được đưa vào
  trạng thái giữ hàng
* Đầu ra (Output):Thành công: Sau 15 phút khách thanh toán xong
  -> Trừ kho vĩnh viễn.Thất bại: Sau 15
  phút không thanh toán
  -> Tự động hoàn kho cho người khác mua.

* 2.So sánh 2 giải pháp đề xuấtTiêu chí
  Giải pháp 1: Sử dụng Database Transaction + Trạng thái "Pending"
Cơ chế: Khi khách nhấn nút, một Transaction được mở ra để cập nhật trạng thái đơn hàng và trừ kho ngay lập tức.
Ưu điểm: Tốc độ phản hồi cực nhanh (Real-time), khách hàng biết ngay mình đã giữ được hàng hay chưa. Tiết kiệm tài
nguyên vì chỉ xử lý khi có yêu cầu.
Nhược điểm: Nếu lượng khách hàng giữ hàng quá lớn mà không mua, kho sẽ bị trống ảo, gây thiệt hại doanh thu nếu không có
cơ chế dọn dẹp.

Giải pháp 2: Sử dụng Hibernate Interceptor hoặc Scheduled Task
Cơ chế: Thiết lập một tiến trình chạy ngầm (Background Job) để quét định kỳ các đơn hàng trong cơ sở dữ liệu.
Ưu điểm: Đảm bảo tính triệt để trong việc thu hồi tài nguyên (kho hàng). Giải quyết được các trường hợp khách hàng tắt
trình duyệt hoặc mất kết nối đột ngột.
Nhược điểm: Có độ trễ (Delay) nhất định tùy vào chu kỳ quét. Tiêu tốn tài nguyên hệ thống (CPU/RAM) do phải duy trì
luồng chạy liên tục.

-> kết hợp 2 giải pháp