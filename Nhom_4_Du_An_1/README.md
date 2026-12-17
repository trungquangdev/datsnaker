# Nhóm 4 Dự Án 1 – Giày thể thao

Tên dự án: Nhóm 4 Dự Án 1. Website: Giày thể thao. Công nghệ: Java 17, Spring Boot, Thymeleaf, Spring Data JPA, SQL Server.

## 1. Yeu cau
- JDK 17
- IntelliJ IDEA
- Maven (IntelliJ co the tu tai)
- SQL Server va SQL Server Management Studio (SSMS)

## 2. Tao database
Mo SSMS, chay lan luot:
1. `database/01_create_database.sql`
2. `database/02_sample_data.sql`

## 3. Cau hinh ket noi
Mo `src/main/resources/application.properties`, sua:
- `spring.datasource.username`
- `spring.datasource.password`
- Neu can, sua ten instance/port trong `spring.datasource.url`.
Mac dinh dung `localhost:1433`, database `Nhom4_DuAnn1`, `trustServerCertificate=true`.

## 4. Chay
Mo folder Giày thể thao trong IntelliJ, chon Maven reload, sau do chay `DatSneakerApplication`.
Truy cap http://localhost:8080

## 5. Tai khoan
Dang ky tai khoan khach hang tai `/register`.
Tai khoan admin mau duoc tao boi SQL script:
- username: `admin`
- password: `Admin@123`
Luu y: password admin mau la BCrypt hash cua `Admin@123`. Doi mat khau ngay khi dung that.

## 6. Chuc nang
- Trang chu, danh sach giay, tim kiem
- Chi tiet san pham, chon size
- Gio hang theo session
- Dang ky / dang nhap / dang xuat
- Dat hang va xem lich su don hang
- Admin xem dashboard, them/sua/xoa san pham, xem don hang

Day la project hoc tap. Truoc khi dua len internet can bo sung CSRF, phan quyen bang Spring Security, validate dau vao day du, bao mat cau hinh va tich hop cong thanh toan.
