## Phần 1 - Phân tích (I/O) và Thiết kế giải pháp

### 1. Input / Output

#### Input
Client gửi request rút tiền, ví dụ:
```json
{
  "withdrawAmount": 60000
}

Trong đó:

withdrawAmount: số tiền khách hàng muốn rút
Output

Hợp lệ:

withdrawAmount >= 50000
withdrawAmount % 10000 == 0

→ Request được chấp nhận và xử lý tiếp.

Không hợp lệ:

withdrawAmount = null
withdrawAmount < 50000
withdrawAmount không chia hết cho 10.000
withdrawAmount là số âm

→ Trả lỗi validation (400 Bad Request) kèm message phù hợp.

2. Vấn đề & Bẫy dữ liệu
Annotation có sẵn như @Min, @Max, @NotNull không xử lý được điều kiện "bội số của 10.000".
Nếu viết if-else trong Controller:
Vi phạm Clean Code
Logic bị phân tán
Khó bảo trì và tái sử dụng
Bẫy dữ liệu:
null
số âm (ví dụ: -50000)
số không chia hết cho 10.000 (ví dụ: 55000)
3. Giải pháp đề xuất

Sử dụng Custom Annotation:

@MultipleOfTenThousand

Kết hợp với:

@NotNull
@Min(50000)

Mục tiêu:

Tách logic validation khỏi Controller
Tái sử dụng được
Tuân thủ chuẩn Bean Validation (JSR 380)
Code sạch, dễ đọc, dễ maintain
4. Pseudocode Validator
Input: withdrawAmount

Bước 1: Nếu value == null
    -> return true
    (để @NotNull xử lý riêng)

Bước 2: Nếu value % 10000 == 0
    -> return true

Bước 3: Ngược lại
    -> return false
5. Best Practice (Quan trọng)
Custom Validator không xử lý null
Để @NotNull xử lý riêng

Lý do:

Tránh trùng trách nhiệm
Thông báo lỗi rõ ràng
Dễ tái sử dụng annotation
6. Luồng kiểm tra logic
Client gửi request
        |
        v
@NotNull ?
        |
   null -> lỗi
        |
        v
@Min(50000) ?
        |
 < 50000 -> lỗi
        |
        v
@MultipleOfTenThousand ?
        |
 không chia hết 10000 -> lỗi
        |
        v
Hợp lệ → xử lý tiếp