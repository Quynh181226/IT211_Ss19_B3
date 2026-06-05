# PHÂN TÍCH TỐI ƯU QUY TRÌNH REFRESH TOKEN

## 1. Vấn đề hiện tại

Hệ thống hiện tại chỉ xóa một Refresh Token cụ thể khi người dùng đăng xuất. Cách làm này chưa đủ linh hoạt trong trường hợp người dùng đăng nhập trên nhiều thiết bị.

Ví dụ: người dùng đăng nhập trên điện thoại và máy tính. Nếu chỉ đăng xuất trên điện thoại, Refresh Token trên máy tính vẫn còn hoạt động.

## 2. Hạn chế

Cơ chế hiện tại có các hạn chế sau:

* Chưa quản lý Refresh Token theo từng thiết bị.
* Chưa có chức năng đăng xuất tất cả thiết bị.
* Chưa có cơ chế dọn dẹp token hết hạn.
* Nếu thiết bị bị mất, token trên thiết bị đó có thể tiếp tục bị sử dụng.

## 3. Giải pháp

Bổ sung trường `deviceId` vào entity `RefreshToken` để định danh từng thiết bị hoặc phiên đăng nhập.

Khi tạo Refresh Token mới, hệ thống gán `deviceId` cho token. Giá trị này có thể lấy từ request hoặc tạo bằng UUID.

Khi đăng xuất một thiết bị, hệ thống xóa Refresh Token theo `userId` và `deviceId`.

Khi đăng xuất tất cả thiết bị, hệ thống xóa toàn bộ Refresh Token theo `userId`.

Ngoài ra, hệ thống cần có hàm dọn dẹp các Refresh Token đã hết hạn để tránh tích tụ dữ liệu không cần thiết trong cơ sở dữ liệu.

## 4. Kết luận

Việc bổ sung `deviceId` giúp hệ thống quản lý Refresh Token chính xác theo từng thiết bị. Người dùng có thể đăng xuất riêng một phiên hoặc đăng xuất tất cả các thiết bị, giúp tăng tính bảo mật và cải thiện khả năng quản lý phiên đăng nhập.
