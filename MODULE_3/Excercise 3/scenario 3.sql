USE BankingSystem;

-- Clear out any old versions
DROP PROCEDURE IF EXISTS TransferFunds;

DELIMITER //

CREATE PROCEDURE TransferFunds(
    IN p_source_account_id INT,
    IN p_dest_account_id INT,
    IN p_amount DECIMAL(15,2)
)
BEGIN
    DECLARE v_source_balance DECIMAL(15,2);
    
    -- Disable safe update mode
    SET SQL_SAFE_UPDATES = 0;
    
    -- 1. Fetch current balance of the sender
    SELECT Balance INTO v_source_balance 
    FROM Accounts 
    WHERE AccountID = p_source_account_id;
    
    -- 2. Validate if they have enough money
    IF v_source_balance < p_amount THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Transfer Failed: Insufficient funds in source account.';
    ELSE
        -- 3. Deduct from sender account
        UPDATE Accounts 
        SET Balance = Balance - p_amount, LastModified = NOW() 
        WHERE AccountID = p_source_account_id;
        
        -- 4. Credit to destination account
        UPDATE Accounts 
        SET Balance = Balance + p_amount, LastModified = NOW() 
        WHERE AccountID = p_dest_account_id;
    END IF;
    
    -- Re-enable safe update mode
    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;
-- Test a valid transfer: Move $100 from Account 1 to Account 2
CALL TransferFunds(1, 2, 100.00);

-- Verify the new account balances
SELECT * FROM Accounts;