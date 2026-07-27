USE BankingSystem;

-- 1. Clear old versions
DROP PROCEDURE IF EXISTS pkg_AccountOperations_OpenAccount;
DROP PROCEDURE IF EXISTS pkg_AccountOperations_CloseAccount;

DELIMITER //

-- Routine A: Open a brand new account row
CREATE PROCEDURE pkg_AccountOperations_OpenAccount(
    IN p_acc_id INT, IN p_cust_id INT, IN p_type VARCHAR(20), IN p_bal DECIMAL(15,2)
)
BEGIN
    INSERT INTO Accounts (AccountID, CustomerID, AccountType, Balance, LastModified)
    VALUES (p_acc_id, p_cust_id, p_type, p_bal, NOW());
    SELECT 'New account opened successfully via package.' AS Status;
END //

-- Routine B: Close/Delete an account
CREATE PROCEDURE pkg_AccountOperations_CloseAccount(IN p_acc_id INT)
BEGIN
    SET SQL_SAFE_UPDATES = 0;
    DELETE FROM Accounts WHERE AccountID = p_acc_id;
    SET SQL_SAFE_UPDATES = 1;
    SELECT 'Account closed successfully via package.' AS Status;
END //

DELIMITER ;

-- 2. Commands to run and test Scenario 2
-- Open account 104 for our new customer
CALL pkg_AccountOperations_OpenAccount(104, 4, 'Savings', 750.00);
SELECT * FROM Accounts;

-- (Optional) Test closing the account
CALL pkg_AccountOperations_CloseAccount(104);
SELECT * FROM Accounts;