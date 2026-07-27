USE BankingSystem;

-- Clear out any old versions
DROP PROCEDURE IF EXISTS ProcessMonthlyInterest;

DELIMITER //

CREATE PROCEDURE ProcessMonthlyInterest()
BEGIN
    -- Disable safe update mode for mass updating rows
    SET SQL_SAFE_UPDATES = 0;

    -- Update balance by multiplying by 1.01 (which adds exactly 1%)
    UPDATE Accounts
    SET Balance = Balance * 1.01,
        LastModified = NOW()
    WHERE AccountType = 'Savings';
    
    -- Re-enable safe update mode
    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;
-- Call the procedure to apply the interest
CALL ProcessMonthlyInterest();

-- View your accounts to see the updated savings balances
SELECT * FROM Accounts;