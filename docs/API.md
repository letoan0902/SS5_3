## Tài liệu API - ProductAPI_JPA

Base URL: http://localhost:8080

| Endpoint | Method | Mô tả | Request body mẫu | Response body mẫu (thành công) | Status codes |
|---|---|---|---|---|---|
| /products | GET | Lấy tất cả sản phẩm | Không có | `[{"id":1,"name":"But","price":5000}]` | 200, 500 |
| /products/{id} | GET | Lấy sản phẩm theo id | Không có | `{"id":1,"name":"But","price":5000}` | 200, 404 |
| /products | POST | Tạo mới sản phẩm | `{"name":"Sach","price":30000}` | `{"id":2,"name":"Sach","price":30000}` | 201, 400 |
| /products/{id} | PUT | Cập nhật toàn bộ sản phẩm | `{"name":"But chi","price":7000}` | `{"id":1,"name":"But chi","price":7000}` | 200, 400, 404 |
| /products/{id} | PATCH | Cập nhật một phần (name hoặc price) | `{"price":12000}` | `{"id":1,"name":"But chi","price":12000}` | 200, 400, 404 |
| /products/{id} | DELETE | Xóa sản phẩm theo id | Không có | (không có body) | 204, 404 |

### Quy tắc validation

- POST: `name` không được rỗng, `price` phải lớn hơn 0. Nếu sai trả về 400.
- PUT: client phải gửi đầy đủ `name` và `price`. Nếu thiếu hoặc sai trả về 400.
- PATCH: client gửi một hoặc nhiều trường trong số `name`, `price`. Trường không hợp lệ trả về 400.

### Mã lỗi

| Status | Ý nghĩa |
|---|---|
| 200 | Thành công (GET, PUT, PATCH) |
| 201 | Tạo mới thành công (POST) |
| 204 | Xóa thành công, không có body |
| 400 | Dữ liệu đầu vào không hợp lệ |
| 404 | Không tìm thấy sản phẩm |
| 500 | Lỗi máy chủ |

### Mẫu response lỗi

Lỗi 404:
```json
{
    "timestamp": "2026-05-20T10:00:00",
    "status": 404,
    "error": "Not Found",
    "message": "Không tìm thấy product với id = 999"
}
```

Lỗi 400 (validation):
```json
{
    "timestamp": "2026-05-20T10:00:00",
    "status": 400,
    "error": "Bad Request",
    "errors": {
        "name": "name không được rỗng",
        "price": "price phải lớn hơn 0"
    }
}
```
