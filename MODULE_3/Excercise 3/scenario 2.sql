USE BankingSystem;

-- Clear out any old versions
DROP PROCEDURE IF EXISTS UpdateEmployeeBonus;

DELIMITER //

CREATE PROCEDURE UpdateEmployeeBonus(
    IN p_department VARCHAR(50),
    IN p_bonus_percentage DECIMAL(5,2)
)
BEGIN
    -- Disable safe update mode 
    SET SQL_SAFE_UPDATES = 0;

    -- Update salary by adding the calculated bonus amount
    UPDATE Employees
    SET Salary = Salary + (Salary * (p_bonus_percentage / 100))
    WHERE Department = p_department;
    
    -- Re-enable safe update mode
    SET SQL_SAFE_UPDATES = 1;
END //

DELIMITER ;
-- Give a 10% bonus to everyone in the 'IT' department
CALL UpdateEmployeeBonus('IT', 10.00);

-- Check your employees table to see the updated salaries
SELECT * FROM Employees;