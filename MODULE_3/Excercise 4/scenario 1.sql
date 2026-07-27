USE BankingSystem;

-- Clear out any old versions
DROP FUNCTION IF EXISTS CalculateAge;

DELIMITER //

CREATE FUNCTION CalculateAge(p_dob DATE) 
RETURNS INT
DETERMINISTIC
BEGIN
    DECLARE v_age INT;
    
    -- Calculate the exact difference in years between DOB and today's date
    SET v_age = TIMESTAMPDIFF(YEAR, p_dob, CURDATE());
    
    RETURN v_age;
END //

DELIMITER ;
-- Test calculating the age for someone born on May 15, 1985
SELECT CalculateAge('1985-05-15') AS CalculatedAge;