Hibernate là ORM → nó cần biết loại Database cụ thể để sinh SQL đúng cú pháp.
Nếu không cấu hình:

Hibernate sẽ cố auto-detect từ JDBC connection, nhưng:

Nếu thiếu thông tin
Hoặc driver không đủ metadata

 → Hibernate không biết generate SQL kiểu gì
 → Ném lỗi:
Hibernate Dialect must be explicitly set

Thuộc tính giúp tự động tạo bảng:hibernate.hbm2ddl.auto