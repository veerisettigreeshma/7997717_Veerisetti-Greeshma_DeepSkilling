USE BankingSystem;

-- Create the log tracking table
CREATE TABLE IF NOT EXISTS AuditLog (
    LogID INT AUTO_INCREMENT PRIMARY KEY,
    AccountID INT,
    Action VARCHAR(50),
    Amount DECIMAL(15,2),
    LogTimestamp DATETIME
);
DROP TRIGGER IF EXISTS LogTransaction;

DELIMITER //

CREATE TRIGGER LogTransaction
AFTER INSERT ON Transactions
FOR EACH ROW
BEGIN
    -- Copy details from the NEW transaction record straight into our Audit Log
    INSERT INTO AuditLog (AccountID, Action, Amount, LogTimestamp)
    VALUES (NEW.AccountID, CONCAT('Transaction Type: ', NEW.TransactionType), NEW.Amount, NOW());
END //

DELIMITER ;
-- 1. Insert a mock transaction into the main table
INSERT INTO Transactions (AccountID, TransactionDate, Amount, TransactionType)
VALUES (1, NOW(), 250.00, 'Deposit');

-- 2. Verify that our trigger caught it and wrote an entry in the Audit Log
SELECT * FROM AuditLog;