USE BankingSystem;

-- Clear out any old versions
DROP FUNCTION IF EXISTS HasSufficientBalance;

DELIMITER //

CREATE FUNCTION HasSufficientBalance(
    p_account_id INT,
    p_amount DECIMAL(15,2)
) 
RETURNS BOOLEAN
READS SQL DATA
BEGIN
    DECLARE v_balance DECIMAL(15,2);
    
    -- Fetch the balance of the specific account ID requested
    SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = p_account_id;
    
    -- Compare the balance against the transaction amount
    IF v_balance >= p_amount THEN
        RETURN TRUE;
    ELSE
        RETURN FALSE;
    END IF;
END //

DELIMITER ;
-- Test 1: Check if Account 1 has at least $500 (Should return 1)
SELECT HasSufficientBalance(1, 500.00) AS CanAffordTransaction;

-- Test 2: Check if Account 1 has at least $50,000 (Should return 0)
SELECT HasSufficientBalance(1, 50000.00) AS CanAffordTransaction;