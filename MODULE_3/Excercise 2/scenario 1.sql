USE BankingSystem;

DROP PROCEDURE IF EXISTS SafeTransferFunds;

DELIMITER //

CREATE PROCEDURE SafeTransferFunds(
    IN p_source_account_id INT,
    IN p_dest_account_id INT,
    IN p_amount DECIMAL(15,2)
)
BEGIN
    DECLARE v_source_balance DECIMAL(15,2);
    
    -- Error Handler: If any SQL exception happens, roll back all changes completely
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SELECT 'Transaction Failed: An unexpected database error occurred. Rolled back.' AS ErrorMessage;
    END;

    -- Start the transaction explicitly so we can roll it back if needed
    START TRANSACTION;
    SET SQL_SAFE_UPDATES = 0;

    -- Fetch sender balance
    SELECT Balance INTO v_source_balance FROM Accounts WHERE AccountID = p_source_account_id;

    -- Check for insufficient funds
    IF v_source_balance < p_amount THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Transfer Aborted: Insufficient funds.';
    ELSE
        -- Deduct from sender
        UPDATE Accounts SET Balance = Balance - p_amount, LastModified = NOW() WHERE AccountID = p_source_account_id;
        
        -- Add to receiver
        UPDATE Accounts SET Balance = Balance + p_amount, LastModified = NOW() WHERE AccountID = p_dest_account_id;
        
        -- If everything is fine, save the changes permanently
        COMMIT;
        SELECT 'Transfer completed successfully!' AS Status;
    END IF;

    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;
-- Test 1: Try a successful transfer ($50 from Account 1 to Account 2)
CALL SafeTransferFunds(1, 2, 50.00);

-- Test 2: Try a failed transfer due to insufficient funds ($50,000)
CALL SafeTransferFunds(1, 2, 50000.00);

-- Verify the account balances
SELECT * FROM Accounts;