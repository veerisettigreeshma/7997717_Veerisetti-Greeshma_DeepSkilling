USE BankingSystem;

DROP PROCEDURE IF EXISTS AddNewCustomer;

DELIMITER //

CREATE PROCEDURE AddNewCustomer(
    IN p_customer_id INT,
    IN p_name VARCHAR(100),
    IN p_dob DATE,
    IN p_balance DECIMAL(15,2)
)
BEGIN
    -- 1062 is the MySQL error code for Duplicate Primary Keys
    DECLARE CONTINUE HANDLER FOR 1062
    BEGIN
        SELECT CONCAT('Insertion Failed: A customer with ID ', p_customer_id, ' already exists.') AS ErrorMessage;
    END;

    INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
    VALUES (p_customer_id, p_name, p_dob, p_balance, NOW());

END //

DELIMITER ;
-- Add a brand new clean customer (ID 3)
CALL AddNewCustomer(3, 'Charlie Green', '1995-12-01', 500.00);

-- Try to use ID 1 again (Should show an intentional insertion failure warning)
CALL AddNewCustomer(1, 'Duplicate Entry Test', '2000-01-01', 999.00);