USE LAB3_MaHoaKhoaCongKhai;
GO
SELECT TOP (30) Id, Algorithm, Operation, InputLength, Success, CreatedAt
FROM dbo.History
ORDER BY Id DESC;

SELECT Algorithm, Operation,
       COUNT(*) AS SoLan,
       SUM(CONVERT(int, Success)) AS ThanhCong,
       COUNT(*) - SUM(CONVERT(int, Success)) AS ThatBai
FROM dbo.History
GROUP BY Algorithm, Operation
ORDER BY Algorithm, Operation;
GO
