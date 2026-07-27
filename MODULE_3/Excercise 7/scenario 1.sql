USE BankingSystem;

-- 1. Clear old versions
DROP PROCEDURE IF EXISTS pkg_CustomerManagement_AddCustomer;
DROP PROCEDURE IF EXISTS pkg_CustomerManagement_UpdateCustomer;
DROP FUNCTION IF EXISTS pkg_CustomerManagement_GetBalance;

DELIMITER //

-- Routine A: Add a new customer
CREATE PROCEDURE pkg_CustomerManagement_AddCustomer(
    IN p_id INT, IN p_name VARCHAR(100), IN p_dob DATE, IN p_balance DECIMAL(15,2)
)
BEGIN
    INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
    VALUES (p_id, p_name, p_dob, p_balance, NOW());
    SELECT 'Customer added successfully via package.' AS Status;
END //

-- Routine B: Update customer name
CREATE PROCEDURE pkg_CustomerManagement_UpdateCustomer(
    IN p_id INT, IN p_new_name VARCHAR(100)
)
BEGIN
    SET SQL_SAFE_UPDATES = 0;
    UPDATE Customers SET Name = p_new_name, LastModified = NOW() WHERE CustomerID = p_id;
    SET SQL_SAFE_UPDATES = 1;
    SELECT 'Customer updated successfully via package.' AS Status;
END //

-- Routine C: Function to fetch balance
CREATE FUNCTION pkg_CustomerManagement_GetBalance(p_id INT)
RETURNS DECIMAL(15,2)
READS SQL DATA
BEGIN
    DECLARE v_bal DECIMAL(15,2);
    SELECT Balance INTO v_bal FROM Customers WHERE CustomerID = p_id;
    RETURN v_bal;
END //

DELIMITER ;

-- 2. Commands to run and test Scenario 1
CALL pkg_CustomerManagement_AddCustomer(4, 'David Wright', '1992-07-22', 750.00);
CALL pkg_CustomerManagement_UpdateCustomer(4, 'David K. Wright');
SELECT pkg_CustomerManagement_GetBalance(4) AS CustomerCurrentBalance;
SELECT * FROM Customers;