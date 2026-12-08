# LAB 5 — Hàm băm, chứng chỉ số và BCrypt

Ứng dụng Java Swing trong package `week_05`, dùng Maven và JDK 17 trở lên. Các cửa sổ đều có tệp `.form` đi kèm cho NetBeans GUI Builder.

## Chạy ứng dụng

1. Trong NetBeans, chọn **File → Open Project** và mở thư mục `LAB5_HamBam`. Bấm **Run Project (F6)** để chạy `week_05.frm_Menu`. Trên Windows, có thể mở `Chay_LAB5.cmd`.
2. Nếu thiết lập trên máy mới, mở SQL Server Management Studio (SSMS) bằng Windows Authentication rồi chạy lần lượt [`01_TAO_CSDL.sql`](SQL/01_TAO_CSDL.sql) và [`02_TAO_TAI_KHOAN.sql`](SQL/02_TAO_TAI_KHOAN.sql). SQL Server Express cần bật TCP/IP và chế độ SQL Server Authentication để dùng tài khoản lab.
3. Mở **Kết nối SQL Server**, kiểm tra máy chủ `127.0.0.1`, cổng `14333`, database `LAB5_HamBam` và tài khoản `lab5_user`. Nhập mật khẩu mẫu `LabUser@2026` rồi bấm **Kiểm tra kết nối**. Tùy chọn tin cậy chứng chỉ SQL mặc định dùng cho máy thực hành.
4. Mở **Lịch sử thao tác** để xem các bản ghi mới nhất theo loại, hoặc chạy [`03_KIEM_TRA.sql`](SQL/03_KIEM_TRA.sql) trong SSMS. Băm văn bản, kiểm tra tệp, tạo chứng chỉ và thử BCrypt tại chỗ vẫn chạy khi chưa kết nối SQL.

## Kết quả thực hành

### 5.1–5.2. MD5 và SHA

Băm văn bản theo UTF-8, kể cả dấu tiếng Việt và dấu xuống dòng. Cùng một đầu vào cho cùng một giá trị băm. Thay `abc` thành `abd` làm thay đổi kết quả của cả bốn hàm. MD5 và SHA-1 đã có va chạm thực nghiệm. SHA-256 và SHA-512 thuộc họ SHA-2.

| Đầu vào | MD5 (32 HEX) | SHA-1 (40 HEX) | SHA-256 (64 HEX) | SHA-512 (16/128 HEX đầu) |
| --- | --- | --- | --- | --- |
| `abc` | `900150983cd24fb0d6963f7d28e17f72` | `a9993e364706816aba3e25717850c26c9cd0d89d` | `ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad` | `ddaf35a193617aba` |
| `abd` | `4911e516e5aa21d327512e0c8b197616` | `cb4cc28df0fdbe0ecf9d9662e294b118092a5735` | `a52d159f262b2c6ddb724a61840befc36eb30c88877a4030b65cbe86298449c9` | `1a9840c27a5cf22d` |
| `Tiếng Việt có dấu` | `2685816742a99c7d25709613e8318d83` | `84ad098e86adf3134c58c55700e13a09870c2d01` | `9158d24c799d0d6c5ae12dcff66d47de930edfa121db6882baf9c05438641313` | `da633f4bb999f8de` |

### 5.3. Toàn vẹn tệp

Tạo `hopdong.txt` có nội dung `Hợp đồng 10.000.000 đồng`. Chọn tệp rồi bấm **Tính SHA-256 → Lưu .sha256 → Kiểm tra**. Kết quả là `MATCH`. Sửa `10.000.000` thành `90.000.000` và kiểm tra lại để thấy `MISMATCH`. Khôi phục đúng nội dung ban đầu để thấy `MATCH`. Giá trị trong `.sha256` là mốc đối chiếu, nên giữ nguyên tệp này trong khi sửa tệp gốc.

### 5.4. Chứng chỉ X.509

Bấm **Tạo chứng chỉ** với CN `lab5.local`. Subject trùng Issuer, khóa RSA 2048 bit, chữ ký `SHA256withRSA`, hiệu lực 365 ngày. Bấm **Lưu PEM** rồi **Mở và kiểm tra** để xác minh chữ ký bằng khóa công khai trong chứng chỉ và kiểm tra thời hạn. Có thể đối chiếu bằng `certutil -dump lab5_certificate.pem`. Sửa một byte của chữ ký làm kiểm tra thất bại.

### 5.5. BCrypt và SQL Server

Nhập `MatKhau@123` và bấm **Băm mật khẩu** hai lần. Hai chuỗi `$2a$12$…` dài 60 ký tự khác nhau do salt được sinh ngẫu nhiên. **Đối chiếu BCrypt** thành công với mật khẩu ban đầu và thất bại với `MatKhau@124`. Sau khi kết nối SQL, nhập tên đăng nhập mới, bấm **Đăng ký SQL** rồi thử **Đăng nhập SQL** với cả hai mật khẩu.

| Bảng SQL | Dữ liệu lưu |
| --- | --- |
| `HashHistory` | Thuật toán, loại đầu vào, tên tệp nếu có, giá trị băm và thời gian |
| `CertificateHistory` | Subject DN, serial, vân tay SHA-256 và thời gian tạo |
| `PasswordUsers` | Tên đăng nhập, chuỗi BCrypt và thời gian đăng ký |
| `AuthHistory` | Tên đăng nhập, lượt đăng ký thành công, kết quả đúng/sai khi đăng nhập và thời gian |
