-- Optional SQL authentication setup. Run once as an administrator.
-- Replace REPLACE_WITH_YOUR_OWN_PASSWORD in a local, unsaved query before execution.
-- If a password contains a single quote, escape it as two single quotes in the SQL literal.
USE master;
GO
IF SUSER_ID(N'lab3_user') IS NULL
BEGIN
    DECLARE @password nvarchar(128) = N'REPLACE_WITH_YOUR_OWN_PASSWORD';
    IF @password = N'REPLACE_WITH_' + N'YOUR_OWN_PASSWORD'
        THROW 50001, 'Set a private SQL password before creating lab3_user.', 1;
    DECLARE @statement nvarchar(max) = N'CREATE LOGIN lab3_user WITH PASSWORD = '
        + QUOTENAME(@password, '''') + N', CHECK_POLICY = ON, DEFAULT_DATABASE = LAB3_MaHoaKhoaCongKhai;';
    EXEC sys.sp_executesql @statement;
END;
GO
USE LAB3_MaHoaKhoaCongKhai;
GO
IF SUSER_ID(N'lab3_user') IS NULL
    THROW 50002, 'The SQL login lab3_user does not exist.', 1;
IF DATABASE_PRINCIPAL_ID(N'lab3_user') IS NULL
    CREATE USER lab3_user FOR LOGIN lab3_user;
GRANT SELECT, INSERT ON OBJECT::dbo.History TO lab3_user;
GO
