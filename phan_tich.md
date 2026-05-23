
1. **Không thể kiểm soát và lọc mức độ log (Log Levels)**
    - System.out.println() chỉ in ra thông tin thô, không có khái niệm về các cấp độ như INFO, WARN, ERROR, hay DEBUG.
    - Trên Production, chúng ta cần tắt các log chi tiết (DEBUG/INFO) để giảm tải I/O và chỉ giữ lại các lỗi nghiêm trọng (ERROR). System.out.println() luôn in ra, gây nhiễu thông tin và khó theo dõi sự cố thực sự.

2. **Hiệu năng hệ thống bị suy giảm nghiêm trọng**
    - Việc ghi log qua System.out (Standard Output) là thao tác đồng bộ (blocking) và chậm, đặc biệt khi hệ thống chịu tải cao (như trong Flash Sale).
    - Nó không hỗ trợ cơ chế ghi log bất đồng bộ (Asynchronous logging) như Logback hay Log4j2, dẫn đến việc luồng xử lý chính của ứng dụng bị chặn lại khi ghi log, gây ra độ trễ (latency) hoặc timeout.

3. **Thiếu khả năng quản lý vòng đời và định dạng log**
    - System.out.println() không hỗ trợ cấu hình để tự động xoay file log (Log Rotation) theo kích thước hoặc thời gian, dẫn đến việc ổ đĩa có thể bị đầy nếu log chạy liên tục.
    - Dữ liệu ghi ra không có cấu trúc (không phải JSON), không chứa MDC (Mapped Diagnostic Context - ví dụ: User ID, Request ID) để truy vết (trace) luồng xử lý xuyên suốt các dịch vụ trong hệ thống phân tán.
    - Khi server khởi động lại, dữ liệu in ra console thường bị mất ngay lập tức nếu không  được cấu hình đặc biệt bởi container, khiến việc debug các lỗi thời điểm trước đó trở nên bất khả thi.