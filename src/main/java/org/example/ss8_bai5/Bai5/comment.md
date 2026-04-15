Danh sách công cụ/Annotation cho từng quy tắc nghiệp vụ
- Mã Tour (tourCode):
- Annotation chuẩn: @NotBlank
- Custom field-level annotation: @ValidTourCode (regex ^(VN|INT)_[0-9]{5}$)
- Giá tiền (adultPrice và childPrice):
- Annotation chuẩn: @Positive cho cả hai trường
- Custom class-level annotation: @ValidPrice (logic: childPrice <= adultPrice)
- Lịch trình (startDate, endDate):
- Annotation chuẩn:
- @FutureOrPresent cho startDate (ngày khởi hành phải từ hôm nay trở đi)
- Custom class-level annotation: @ValidDateRange (logic: endDate.isAfter(startDate))

Luồng dữ liệu

[User]
|
| 1. Submit Form (Browser gửi dữ liệu TourDto)
v
[Spring Controller - TourController @PostMapping]
|
| 2. Binding dữ liệu vào TourDto
v
[Hibernate Validator + Custom Validator]
|
| 3. Kiểm tra:
|    - @NotBlank, @Positive, @FutureOrPresent (annotation chuẩn)
|    - @ValidTourCode (field-level custom)
|    - @ValidPrice, @ValidDateRange (class-level custom)
v
[BindingResult]
|
| 4a. Nếu có lỗi → BindingResult chứa error
|     Controller trả về Thymeleaf template "create-tour.html"
|     Form hiển thị lại dữ liệu cũ + lỗi đỏ dưới ô nhập
|
| 4b. Nếu không lỗi → Controller gọi service lưu Tour vào DB
|     Redirect sang danh sách Tour
v
[Thymeleaf View hiển thị cho User]


Kịch bản phần 3 :

Test Case 1: Mã Tour sai định dạng
- Input: tourCode = "VN12345" (thiếu dấu gạch dưới _)
- Kỳ vọng:
- Validator @ValidTourCode phát hiện không khớp regex ^(VN|INT)_[0-9]{5}$.
- BindingResult ghi nhận lỗi, trả về form với thông báo đỏ dưới ô nhập.
- Không crash 500, vì lỗi được xử lý ở tầng validation.

Test Case 2: Giá trẻ em cao hơn người lớn
- Input: adultPrice = 1000, childPrice = 1200
- Kỳ vọng:
- @Positive xác nhận cả hai giá trị > 0.
- Nhưng custom class-level @ValidPrice phát hiện childPrice > adultPrice.
- BindingResult trả về lỗi “Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn”.
- Không crash 500, vì hệ thống chỉ trả về form với lỗi thay vì lưu DB.

Test Case 3: Ngày kết thúc trước ngày khởi hành
- Input: startDate = 2026-05-01, endDate = 2026-04-30
- Kỳ vọng:
- @FutureOrPresent xác nhận startDate hợp lệ (>= hôm nay).
- Nhưng custom class-level @ValidDateRange phát hiện endDate.isBefore(startDate).
- BindingResult trả về lỗi “Ngày kết thúc phải sau ngày khởi hành”.
- Không crash 500, vì lỗi được hiển thị trên form.