# SS05_4 - REST API Quản lý Product với Spring Data JPA

Dự án Spring Boot tổng hợp 3 bài tập:

- Bài 3: REST API GET và POST với Spring Data JPA + H2.
- Bài 4: Mở rộng PUT, PATCH, DELETE.
- Bài 5: Postman Collection với test script và tài liệu API.

## Công nghệ sử dụng

- Java 17
- Spring Boot 4.0.6
- Spring Web, Spring Data JPA, Spring Validation
- H2 Database (in-memory)
- Lombok
- Gradle

## Cấu trúc dự án

```
src/main/java/org/example/ss05_4/
├── Ss054Application.java
├── controller/
│   └── ProductController.java
├── entity/
│   └── Product.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository/
│   └── ProductRepository.java
└── service/
    └── ProductService.java

src/main/resources/
└── application.properties

postman/
└── ProductAPI_JPA.postman_collection.json

docs/
└── API.md
```

## Chạy dự án

```bash
gradlew.bat bootRun
```

Server chạy tại: http://localhost:8080

H2 Console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:productdb`
- User: `sa` (bỏ trống password)

## Endpoint

| Method | URL | Mô tả |
|---|---|---|
| GET | /products | Lấy danh sách |
| GET | /products/{id} | Lấy chi tiết |
| POST | /products | Tạo mới |
| PUT | /products/{id} | Cập nhật toàn bộ |
| PATCH | /products/{id} | Cập nhật một phần |
| DELETE | /products/{id} | Xóa |

Chi tiết xem [docs/API.md](docs/API.md).

## Test với Postman

1. Mở Postman, chọn `Import` rồi chọn file `postman/ProductAPI_JPA.postman_collection.json`.
2. Chạy bằng Postman Runner theo thứ tự đã sắp xếp trong collection.
3. Các request POST tạo sản phẩm sẽ tự động lưu `productId` vào collection variable, dùng cho các request GET, PUT, PATCH, DELETE phía sau.

## Kịch bản test

| Bước | Request | Kết quả mong đợi |
|---|---|---|
| 1 | GET /products | 200, danh sách rỗng (lần đầu) |
| 2 | POST /products body hợp lệ | 201, response có id |
| 3 | POST /products body sai | 400, errors có name và price |
| 4 | GET /products/{productId} | 200, đúng sản phẩm |
| 5 | GET /products/999999 | 404 |
| 6 | PUT /products/{productId} | 200, dữ liệu đã cập nhật |
| 7 | PUT /products/999999 | 404 |
| 8 | PATCH /products/{productId} với price | 200, price thay đổi |
| 9 | DELETE /products/{productId} | 204 |
| 10 | DELETE /products/999999 | 404 |
| 11 | GET /products/{productId} sau DELETE | 404 |
