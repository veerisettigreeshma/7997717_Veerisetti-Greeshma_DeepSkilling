USE BankingSystem;

-- Clear out any old versions
DROP TRIGGER IF EXISTS UpdateLastModified;

DELIMITER //

CREATE TRIGGER UpdateLastModified
BEFORE UPDATE ON Customers
FOR EACH ROW
BEGIN
    -- Automatically set the LastModified column to the current timestamp
    SET NEW.LastModified = NOW();
END //

DELIMITER ;
-- 1. View John Doe's row before updating
SELECT * FROM Customers WHERE CustomerID = 1;

-- 2. Update John Doe's balance (This activates the trigger automatically)
UPDATE Customers SET Balance = 1200.00 WHERE CustomerID = 1;

-- 3. Check his row again—notice the LastModified timestamp changed on its own!
SELECT * FROM Customers WHERE CustomerID = 1;