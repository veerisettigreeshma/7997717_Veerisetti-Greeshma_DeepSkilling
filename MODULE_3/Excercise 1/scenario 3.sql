USE BankingSystem;

-- 1. Clear out the old version
DROP PROCEDURE IF EXISTS TransferFunds;

-- 2. Use the delimiter to group the code block
DELIMITER //

CREATE PROCEDURE TransferFunds(
    IN p_source_account_id INT,
    IN p_dest_account_id INT,
    IN p_amount DECIMAL(15,2)
)
BEGIN
    DECLARE v_source_balance DECIMAL(15,2);
    
    -- 3. Temporarily turn off Safe Update Mode
    SET SQL_SAFE_UPDATES = 0;
    
    -- Check the current balance of the sender
    SELECT Balance INTO v_source_balance 
    FROM Accounts 
    WHERE AccountID = p_source_account_id;
    
    -- Check if they have enough money
    IF v_source_balance < p_amount THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Transfer Failed: Insufficient funds';
    ELSE
        -- Deduct from sender
        UPDATE Accounts 
        SET Balance = Balance - p_amount, LastModified = NOW() 
        WHERE AccountID = p_source_account_id;
        
        -- Add to receiver (Fixed parameter name here to p_dest_account_id)
        UPDATE Accounts 
        SET Balance = Balance + p_amount, LastModified = NOW() 
        WHERE AccountID = p_dest_account_id;
    END IF;
    
    -- 4. Turn Safe Update Mode back on
    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;
-- Call the transfer program
CALL TransferFunds(1, 2, 150.00);

-- Check your accounts table to see the brand new balances!
SELECT * FROM Accounts;