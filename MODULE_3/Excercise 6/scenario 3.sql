USE BankingSystem;

-- 1. Create the procedure
DROP PROCEDURE IF EXISTS UpdateLoanInterestRates;

DELIMITER //
CREATE PROCEDURE UpdateLoanInterestRates()
BEGIN
    DECLARE v_loan_id INT;
    DECLARE v_done INT DEFAULT 0;
    
    -- Define cursor to fetch all Loan IDs row by row
    DECLARE loan_cursor CURSOR FOR SELECT LoanID FROM Loans;
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET v_done = 1;
    
    OPEN loan_cursor;
    SET SQL_SAFE_UPDATES = 0;
    
    read_loop: LOOP
        FETCH loan_cursor INTO v_loan_id;
        IF v_done = 1 THEN
            LEAVE read_loop;
        END IF;
        
        -- Increase interest rate by 0.5% for each loan entry
        UPDATE Loans 
        SET InterestRate = InterestRate + 0.50 
        WHERE LoanID = v_loan_id;
    END LOOP;
    
    SET SQL_SAFE_UPDATES = 1;
    CLOSE loan_cursor;
    SELECT 'Loan interest rates updated successfully.' AS Status;
END //
DELIMITER ;

-- 2. Commands to run and test
CALL UpdateLoanInterestRates();
SELECT * FROM Loans;