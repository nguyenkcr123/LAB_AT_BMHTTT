# LAB3 Mã hóa khóa công khai

Project Maven `LAB3_MaHoaKhoaCongKhai`, package `week_03`. Yêu cầu JDK 17 trở lên. Các tệp `.form` nằm cùng lớp Swing tương ứng để NetBeans có thể mở tab **Design**.

## Chạy bài thực hành

- **Windows (JDK x64)** — mở `Chay_LAB3.cmd` từ thư mục project. Maven Wrapper biên dịch và tải JDBC driver cùng DLL xác thực Windows vào `target`.
- **NetBeans** — mở thư mục chứa `pom.xml`, chọn **Clean and Build**, sau đó **Run Project** (F6). Để chạy RSA console, mở `week_03.RSADemo` và chọn **Run File** (Shift+F6). Nhập `2048` hoặc `3072`, rồi nhập `HELLO RSA`.
- **Maven CLI** — chạy `mvn clean package`, sau đó `mvn exec:java`. Có thể dùng `./mvnw` hoặc `.\mvnw.cmd` thay cho `mvn`. Sau khi build, chạy riêng RSA bằng `java -cp target/classes week_03.RSADemo 2048 "HELLO RSA"` và lặp lại với `3072`.

## Kết nối cơ sở dữ liệu

1. Trong SSMS, chạy `SQL/01_Tao_CSDL.sql` bằng tài khoản được phép tạo database. Máy dùng trong bài có SQL Server Express tại `127.0.0.1:14333`. Nếu dùng cổng khác, sửa trường **Cổng** trong ứng dụng.
2. Mở **Kết nối SQL Server**. Khi chạy bằng `Chay_LAB3.cmd`, giữ **Dùng Windows Authentication** và bấm **Test Connection**. Khi chạy từ NetBeans, có thể đặt `-Djava.library.path=<đường dẫn tuyệt đối tới target/native>` trong VM options sau lệnh `mvn package -Pwindows-auth`. JDBC dùng DLL đúng phiên bản và kiến trúc JDK. [Tài liệu Microsoft về xác thực Windows](https://learn.microsoft.com/en-us/sql/connect/jdbc/building-the-connection-url?view=sql-server-ver17)
3. Để dùng SQL Authentication, chạy `SQL/02_Tao_TaiKhoan_LAB.sql` với mật khẩu do bạn tự đặt trong một cửa sổ truy vấn cục bộ. Bỏ chọn Windows Authentication, nhập tài khoản và thử kết nối. Tài khoản ví dụ chỉ được SELECT và INSERT vào `dbo.History`.
4. Thực hiện các bài từ menu, mở **Xem lịch sử** và bấm **Tải lại** khi cần. Chạy `SQL/03_KiemTra_LichSu.sql` trong SSMS để xem 30 dòng gần nhất và thống kê theo thuật toán, thao tác.

Ứng dụng ghi loại thao tác, thuật toán, trạng thái và độ dài đầu vào. Độ dài là số byte UTF-8 với Encrypt, Sign và Verify. Với Decrypt, đó là số byte sau khi giải Base64, hoặc số byte UTF-8 của dữ liệu nhận được nếu Base64 sai. Ứng dụng chỉ giữ cấu hình kết nối trong phiên chạy. Nếu chưa kết nối, bài mật mã vẫn chạy và form báo lịch sử chưa được ghi.

## Dữ liệu kiểm thử

| Bài | Thao tác | Kết quả |
| --- | --- | --- |
| 3.1 RSA Console | Chạy `HELLO RSA` với 2048 và 3072 bit | Khôi phục đúng. Bản rõ tối đa lần lượt 190 và 318 byte |
| 3.2 RSA Swing | Tạo khóa, Encrypt hai lần cùng bản rõ, rồi Decrypt | Hai bản mã khác nhau và đều giải mã đúng |
| 3.3 ECC | Encrypt `HELLO ECC`, lưu cặp khóa, tạo cặp khác, Decrypt, nạp lại cặp đã lưu | Khóa khác bị GCM từ chối. Nạp đúng khóa giải mã lại được |
| 3.4 RSA + AES | Nạp mẫu, Encrypt, Decrypt, bấm **Sửa bản mã**, Decrypt lần nữa | Văn bản đầy đủ trong lần đầu. GCM từ chối bản mã đã sửa |
| 3.5 ECDSA | Ký `THONG DIEP A`, Verify, đổi thành `THONG DIEP B`, Verify. Thử lại thông điệp gốc sau khi tạo khóa mới | VALID, INVALID, INVALID |

**Save Keys** cho phép lưu khóa công khai hoặc lưu cặp khóa thử nghiệm trong tệp `.lab3key`. Với cặp khóa, khóa riêng PKCS#8 được bảo vệ bằng PBKDF2-HMAC-SHA256 và AES-256-GCM. Tệp có khóa công khai dùng được cho Encrypt hoặc Verify theo mục đích của form. Các khóa riêng được ẩn trên giao diện.

Ảnh chạy bài nằm trong thư mục `ANH` của hồ sơ LAB3.
