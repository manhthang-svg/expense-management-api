# Expense Calendar API

Backend Spring Boot cho website quản lý chi tiêu cá nhân theo lịch. API không yêu cầu đăng nhập.

## Chạy backend

1. Điền tài khoản MySQL trong `src/main/resources/application-local.example.yml`. File này được import tự động cho dự án cá nhân.
2. Database `expense-management` sẽ được tạo tự động nếu chưa tồn tại.
3. Chạy:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend mặc định chạy tại `http://localhost:8080`. Flyway tự tạo bảng `expenses` khi khởi động.

## API chi tiêu

- `GET /api/expenses?startDate=2026-07-01&endDate=2026-07-31`
- `GET /api/expenses/summary?startDate=2026-07-01&endDate=2026-07-31`
- `POST /api/expenses`
- `PUT /api/expenses/{id}`
- `DELETE /api/expenses/{id}`

Swagger UI: `http://localhost:8080/swagger-ui.html`.
