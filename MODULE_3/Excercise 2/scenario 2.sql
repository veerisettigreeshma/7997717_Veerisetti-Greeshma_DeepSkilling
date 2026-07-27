USE BankingSystem;

DROP PROCEDURE IF EXISTS UpdateSalary;

DELIMITER //

CREATE PROCEDURE UpdateSalary(
    IN p_employee_id INT,
    IN p_percentage DECIMAL(5,2)
)
BEGIN
    DECLARE v_exists INT DEFAULT 0;

    -- Check if the employee exists in the table
    SELECT COUNT(*) INTO v_exists FROM Employees WHERE EmployeeID = p_employee_id;

    IF v_exists = 0 THEN
        -- If employee does not exist, throw a custom error message
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Error: Employee ID does not exist.';
    ELSE
        SET SQL_SAFE_UPDATES = 0;
        
        -- Apply the percentage increase to the salary
        UPDATE Employees 
        SET Salary = Salary + (Salary * (p_percentage / 100))
        WHERE EmployeeID = p_employee_id;
        
        SET SQL_SAFE_UPDATES = 1;
        SELECT 'Employee salary updated successfully!' AS Status;
    END IF;
END //

DELIMITER ;
-- Test 1: Update an existing employee (Employee 1 gets a 5% raise)
CALL UpdateSalary(1, 5.00);

-- Test 2: Try an employee ID that does not exist (ID 999)
CALL UpdateSalary(999, 10.00);

-- Verify employee data
SELECT * FROM Employees;