USE BankingSystem;

-- 1. Clear out the old saved version
DROP PROCEDURE IF EXISTS UpdateEmployeeBonus;

-- 2. Use the delimiter so MySQL compiles the whole block cleanly
DELIMITER //

CREATE PROCEDURE UpdateEmployeeBonus(
    IN p_department VARCHAR(50),
    IN p_bonus_percentage DECIMAL(5,2)
)
BEGIN
    -- 3. Temporarily turn off Safe Update Mode
    SET SQL_SAFE_UPDATES = 0;

    -- 4. Apply the bonus calculation
    UPDATE Employees
    SET Salary = Salary + (Salary * (p_bonus_percentage / 100))
    WHERE Department = p_department;
    
    -- 5. Turn Safe Update Mode back on
    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;
-- Call the procedure
CALL UpdateEmployeeBonus('IT', 10.00);

-- Check your employees table to see Bob Brown's updated salary!
SELECT * FROM Employees;