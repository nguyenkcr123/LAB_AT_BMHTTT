USE master;
GO
IF DB_ID(N'LAB5_HamBam') IS NULL
    CREATE DATABASE LAB5_HamBam;
GO
USE LAB5_HamBam;
GO
IF OBJECT_ID(N'dbo.HashHistory', N'U') IS NULL
    CREATE TABLE dbo.HashHistory (
        Id BIGINT IDENTITY(1,1) PRIMARY KEY,
        Algorithm VARCHAR(16) NOT NULL,
        InputType VARCHAR(10) NOT NULL,
        FileName NVARCHAR(260) NULL,
        HashValue CHAR(128) NOT NULL,
        CreatedAt DATETIME2(0) NOT NULL DEFAULT SYSDATETIME()
    );
GO
IF OBJECT_ID(N'dbo.PasswordUsers', N'U') IS NULL
    CREATE TABLE dbo.PasswordUsers (
        Id INT IDENTITY(1,1) PRIMARY KEY,
        Username NVARCHAR(100) NOT NULL UNIQUE,
        PasswordHash VARCHAR(100) NOT NULL,
        CreatedAt DATETIME2(0) NOT NULL DEFAULT SYSDATETIME()
    );
GO
IF OBJECT_ID(N'dbo.CertificateHistory', N'U') IS NULL
    CREATE TABLE dbo.CertificateHistory (
        Id INT IDENTITY(1,1) PRIMARY KEY,
        SubjectDN NVARCHAR(500) NOT NULL,
        SerialHex VARCHAR(64) NOT NULL,
        Sha256Fingerprint CHAR(64) NOT NULL,
        CreatedAt DATETIME2(0) NOT NULL DEFAULT SYSDATETIME()
    );
GO
IF OBJECT_ID(N'dbo.AuthHistory', N'U') IS NULL
    CREATE TABLE dbo.AuthHistory (
        Id BIGINT IDENTITY(1,1) PRIMARY KEY,
        Username NVARCHAR(100) NOT NULL,
        Operation VARCHAR(10) NOT NULL CHECK (Operation IN ('REGISTER', 'LOGIN')),
        Succeeded BIT NOT NULL,
        CreatedAt DATETIME2(0) NOT NULL DEFAULT SYSDATETIME()
    );
GO
