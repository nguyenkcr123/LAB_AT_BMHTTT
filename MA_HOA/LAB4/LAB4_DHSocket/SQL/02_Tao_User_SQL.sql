-- Tài khoản mẫu của đề, chỉ dùng cho máy thực hành.
USE master;
GO
IF SUSER_ID(N'lab4_user') IS NULL
    CREATE LOGIN lab4_user WITH PASSWORD = N'LabUser@2026', CHECK_POLICY = ON;
GO
USE LAB4_DHSocket;
GO
IF DATABASE_PRINCIPAL_ID(N'lab4_user') IS NULL
    CREATE USER lab4_user FOR LOGIN lab4_user;
GO
GRANT SELECT, INSERT ON dbo.EventHistory TO lab4_user;
GO
