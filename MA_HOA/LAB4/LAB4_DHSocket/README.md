# LAB 4 Diffie–Hellman và TCP Socket

**Phạm Công Nguyên · MSSV 1150080027 · Lớp 11_ĐH_THMT**

Project Maven `LAB4_DHSocket`, package `week_04`, chạy với JDK 17 trở lên. Mở thư mục chứa `pom.xml` trong NetBeans rồi bấm **Run Project**. Các tệp `.form` đi kèm cho phép mở tab **Design**. Trên Windows cũng có thể chạy `Chay_LAB4.cmd`. Lần đầu Maven có thể cần Internet để tải thư viện.

## Cấu hình lịch sử SQL Server

1. Kết nối SQL Server bằng tài khoản quản trị, rồi chạy `SQL/01_Tao_CSDL.sql` và `SQL/02_Tao_User_SQL.sql`.
2. Trong ứng dụng, mở **Kết nối SQL Server**. Mặc định là `127.0.0.1:14333`, cơ sở dữ liệu `LAB4_DHSocket`, tài khoản `lab4_user` và mật khẩu lab trong script 02. SQL Server cần bật TCP/IP và hỗ trợ SQL Server Authentication. Điều chỉnh IP hoặc cổng theo máy thực hành.
3. Bấm **Test Connection** trong cùng cửa sổ Menu dùng cho các thao tác. Sau khi thực hành, chọn **Xem lịch sử** hoặc chạy `SQL/03_Kiem_Tra.sql` trong SSMS. Bảng chỉ lưu thời điểm, vai trò, hành động và kết quả. Hai chương trình CLI chạy riêng và hiện nhật ký trên terminal.

## Bài 4.1 Alice Bob và DESCS

1. Mở **Alice** và **Bob**. Bấm **Alice's Key Generate** trước và **Bob's Key Generate** sau.
2. Trên mỗi cửa sổ, bấm **Key Display** để đọc khóa công khai của bên kia, rồi bấm **Make Secret Key**. So sánh vân tay SHA-256.
3. Bấm **Encrypt Secret Key** ở cả hai cửa sổ. Hai khóa DES 16 ký tự HEX phải giống nhau. Thư mục `data_lab4` chứa `A.pub`, `B.pub`, `A.txt` và `B.txt`. Nếu tạo lại cặp khóa, quay về bước 1. Các tệp `.txt` này chứa khóa DES thử, hãy giữ cục bộ.
4. Mở **DESCS**, nạp khóa Alice, nhập bản rõ rồi bấm **Encrypt**. Nạp khóa Bob và bấm **Decrypt** để đối chiếu bản rõ. **Save to File** và **Open File** lưu hoặc nạp lại bản mã Base64 dưới dạng văn bản UTF-8.

## Bài 4.2 Client Server bằng Swing và CLI

Trong Swing, mở **Socket Server** rồi bấm **Start**. Mở **Socket Client**, chọn `127.0.0.1` và cổng `12345`, rồi bấm **Connect**. Đối chiếu vân tay AES ở hai phía. Gõ một thông điệp và bấm **Send to Server**. Server hiển thị bản mã nhận được và bản rõ đã giải mã. Bấm **Disconnect**, kết nối lại và kiểm tra vân tay AES mới. **Stop** đóng cổng lắng nghe và phiên đang kết nối.

Để chạy CLI, mở hai terminal tại thư mục project. Chạy server trước, rồi chạy client.

```bat
Chay_LAB4.cmd server 12345
Chay_LAB4.cmd client 127.0.0.1 12345
```

Trên NetBeans có thể chạy riêng `socket_Server.java` và `socket_Client.java` bằng **Run File**. Gõ `exit` để ngắt client. Dùng Ctrl+C để dừng server CLI. Khi chạy hai máy trong mạng phòng lab hoặc máy ảo, nhập IPv4 của máy server trên client, dùng cùng cổng và cho phép lưu lượng TCP vào cổng đó theo cấu hình mạng lab.

## Thuật toán và giới hạn

- Diffie–Hellman 2048 bit, khóa công khai X.509 biểu diễn bằng Base64. Khóa riêng và bí mật chung ở trong bộ nhớ.
- DES-CBC với IV 8 byte, khóa DES lấy từ 8 byte đầu của SHA-256 với nhãn `LAB4-DES`. DES dùng để minh họa.
- TCP dùng AES-128-GCM, IV 12 byte và thẻ xác thực 16 byte. Khóa AES lấy từ 16 byte đầu của SHA-256 với nhãn `LAB4-AES`. Mỗi thông điệp tối đa 16.000 byte UTF-8.
- Diffie–Hellman ở đây chưa xác thực danh tính. Đối chiếu vân tay qua kênh đáng tin cậy. Ứng dụng thực tế nên sử dụng giao thức có xác thực như TLS.
