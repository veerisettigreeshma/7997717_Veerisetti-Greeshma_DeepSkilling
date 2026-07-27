USE BankingSystem;

DROP TRIGGER IF EXISTS CheckTransactionRules;

DELIMITER //

CREATE TRIGGER CheckTransactionRules
BEFORE INSERT ON Transactions
FOR EACH ROW
BEGIN
    DECLARE v_current_balance DECIMAL(15,2);
    
    -- 1. Look up how much money the account has right now
    SELECT Balance INTO v_current_balance FROM Accounts WHERE AccountID = NEW.AccountID;
    
    -- 2. If it's a withdrawal, verify they aren't pulling out more than they have
    IF NEW.TransactionType = 'Withdrawal' AND NEW.Amount > v_current_balance THEN
        SIGNAL SQLSTATE '45000' 
        SET MESSAGE_TEXT = 'Transaction Rejected: Withdrawal amount exceeds account balance.';
    END IF;
END //

DELIMITER ;
-- 1. Try a small withdrawal that the account can easily afford
INSERT INTO Transactions (AccountID, TransactionDate, Amount, TransactionType)
VALUES (1, NOW(), 50.00, 'Withdrawal');

-- 2. Run this to check the table—you will see the $50 row successfully saved!
SELECT * FROM Transactions;