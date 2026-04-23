1. Phân tích
Code hiện tại không có Transaction nên các lệnh chạy độc lập.
Luồng chạy:
    Update Order → đổi sang "CANCELLED"
    Sau đó mới xử lý hoàn kho
    Nếu lỗi xảy ra ở bước hoàn kho (ví dụ productId = null) → exception

Nhưng:
    Không có rollback
    Session có thể flush → trạng thái "CANCELLED" vẫn lưu DB

Kết quả:
    Đơn hàng: đã CANCELLED
    Kho: chưa hoàn lại số lượng

Thiệt hại:
    Kho bị thiếu hàng (mất tồn kho)
    Dữ liệu sai lệch → ảnh hưởng báo cáo, bán hàng

Nguyên nhân:
    Thiếu beginTransaction()
    Thiếu commit()
    Thiếu rollback()
→ Không đảm bảo tính atomic