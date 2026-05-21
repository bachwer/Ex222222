# Phân tích bài toán chặn hành động bằng ngoại lệ

## Vấn đề hiện tại

Trong `@Before Advice`, hệ thống chỉ sử dụng:

```java
System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");
```

Lệnh `System.out.println(...)` chỉ có tác dụng ghi log ra màn hình, không làm thay đổi luồng điều khiển của chương trình.

## Vì sao `@Before` vẫn cho phương thức gốc chạy

- `@Before` được gọi **trước** method mục tiêu.
- Nếu Advice kết thúc bình thường (khong throw exception), Spring AOP hiểu là kiểm tra da xong va tiep tuc goi method goc.
- Vi vay, chi in canh bao khong du de chan hanh vi `add*`.

## Cách chặn đúng

Để dừng ngay hành động thêm dữ liệu khi user không phải `ADMIN`, Advice phải `throw` exception, ví dụ `RuntimeException` hoặc `AccessDeniedException`.

Khi exception được ném ra trong `@Before`:

- Luồng gọi bị ngắt ngay tại proxy AOP.
- Method gốc (`addProduct`, `add*`) không được thực thi.
- He thong co the bat exception o tang cao hon de tra ve thong bao loi phu hop.

## Kết luận

`System.out.println` chi la log, khong phai co che bao mat.
Muốn cưỡng chế phân quyền trong AOP, cần ném exception trong Advice để chặn cứng việc thực thi method không hợp lệ.


