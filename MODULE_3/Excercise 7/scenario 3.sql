USE BankingSystem;

-- 1. Clear old versions
DROP PROCEDURE IF EXISTS pkg_StaffManagement_HireEmployee;
DROP PROCEDURE IF EXISTS pkg_StaffManagement_UpdateSalary;
DROP FUNCTION IF EXISTS pkg_StaffManagement_GetAnnualSalary;

DELIMITER //

-- Routine A: Hire a new employee
CREATE PROCEDURE pkg_StaffManagement_HireEmployee(
    IN p_emp_id INT, IN p_name VARCHAR(100), IN p_dept VARCHAR(50), IN p_salary DECIMAL(15,2)
)
BEGIN
    INSERT INTO Employees (EmployeeID, Name, Department, Salary, HireDate)
    VALUES (p_emp_id, p_name, p_dept, p_salary, CURDATE());
    SELECT 'Employee hired successfully via package.' AS Status;
END //

-- Routine B: Update employee salary base details
CREATE PROCEDURE pkg_StaffManagement_UpdateSalary(
    IN p_emp_id INT, IN p_new_salary DECIMAL(15,2)
)
BEGIN
    SET SQL_SAFE_UPDATES = 0;
    UPDATE Employees SET Salary = p_new_salary WHERE EmployeeID = p_emp_id;
    SET SQL_SAFE_UPDATES = 1;
    SELECT 'Employee salary updated successfully via package.' AS Status;
END //

-- Routine C: Function to calculate estimated annual earnings
CREATE FUNCTION pkg_StaffManagement_GetAnnualSalary(p_emp_id INT)
RETURNS DECIMAL(15,2)
READS SQL DATA
BEGIN
    DECLARE v_monthly_salary DECIMAL(15,2);
    SELECT Salary INTO v_monthly_salary FROM Employees WHERE EmployeeID = p_emp_id;
    -- Multiply monthly base by 12 months
    RETURN v_monthly_salary * 12;
END //

DELIMITER ;

-- 2. Commands to run and test Scenario 3
-- Hire a new employee (ID 3)
CALL pkg_StaffManagement_HireEmployee(3, 'Edward Stark', 'HR', 4500.00);

-- Update Edward's monthly salary to $5000
CALL pkg_StaffManagement_UpdateSalary(3, 5000.00);

-- Calculate his total annual earnings based on the updated package function
SELECT pkg_StaffManagement_GetAnnualSalary(3) AS EstimatedAnnualSalary;

-- View the updated employees table to confirm changes
SELECT * FROM Employees;