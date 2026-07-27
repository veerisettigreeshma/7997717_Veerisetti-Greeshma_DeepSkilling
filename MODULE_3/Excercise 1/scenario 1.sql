USE BankingSystem;

-- Clear out any old versions
DROP PROCEDURE IF EXISTS ProcessMonthlyInterest;

-- Change delimiter so MySQL reads this as one whole block
DELIMITER //

CREATE PROCEDURE ProcessMonthlyInterest()
BEGIN
    -- Turn off the safe update block temporarily
    SET SQL_SAFE_UPDATES = 0;

    -- Run the interest update
    UPDATE Accounts
    SET Balance = Balance * 1.01,
        LastModified = NOW()
    WHERE AccountType = 'Savings';
    
    -- Turn safe updates back on for system protection
    SET SQL_SAFE_UPDATES = 1;
END //

-- Reset delimiter back to normal
DELIMITER ;

-- Call the procedure to run the logic
CALL ProcessMonthlyInterest();

-- View your updated accounts table!
SELECT * FROM Accounts;