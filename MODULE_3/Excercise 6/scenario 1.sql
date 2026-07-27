USE BankingSystem;

-- 1. Create the procedure
DROP PROCEDURE IF EXISTS GenerateMonthlyStatements;

DELIMITER //
CREATE PROCEDURE GenerateMonthlyStatements()
BEGIN
    -- Pull all current month transactions directly into one clean table format
    SELECT CONCAT('Account ID: ', AccountID, ' | Date: ', TransactionDate, ' | Action: ', TransactionType, ' | Amount: $', Amount) AS 'Monthly Statement Logs'
    FROM Transactions 
    WHERE MONTH(TransactionDate) = MONTH(NOW()) 
      AND YEAR(TransactionDate) = YEAR(NOW());
END //
DELIMITER ;

-- 2. Command to run and test
CALL GenerateMonthlyStatements();