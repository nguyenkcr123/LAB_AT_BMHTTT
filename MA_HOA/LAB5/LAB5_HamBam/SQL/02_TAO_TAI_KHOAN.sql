-- Tài khoản mẫu của đề, chỉ dùng cho máy thực hành.
USE master;
GO
IF SUSER_ID(N'lab5_user') IS NULL
    CREATE LOGIN lab5_user WITH PASSWORD = N'LabUser@2026', CHECK_POLICY = ON;
GO
USE LAB5_HamBam;
GO
IF DATABASE_PRINCIPAL_ID(N'lab5_user') IS NULL
    CREATE USER lab5_user FOR LOGIN lab5_user;
GO
GRANT SELECT, INSERT ON dbo.HashHistory TO lab5_user;
GRANT SELECT, INSERT ON dbo.PasswordUsers TO lab5_user;
GRANT SELECT, INSERT ON dbo.CertificateHistory TO lab5_user;
GRANT SELECT, INSERT ON dbo.AuthHistory TO lab5_user;
GO
