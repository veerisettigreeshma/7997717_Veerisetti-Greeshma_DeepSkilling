USE BankingSystem;

-- 1. Create the procedure
DROP PROCEDURE IF EXISTS ApplyAnnualFee;

DELIMITER //
CREATE PROCEDURE ApplyAnnualFee()
BEGIN
    DECLARE v_acc_id INT;
    DECLARE v_done INT DEFAULT 0;
    
    -- Define cursor to fetch all account IDs row by row
    DECLARE acc_cursor CURSOR FOR SELECT AccountID FROM Accounts;
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET v_done = 1;
    
    OPEN acc_cursor;
    SET SQL_SAFE_UPDATES = 0;
    
    read_loop: LOOP
        FETCH acc_cursor INTO v_acc_id;
        IF v_done = 1 THEN
            LEAVE read_loop;
        END IF;
        
        -- Deduct a 1% fee from balance row by row
        UPDATE Accounts 
        SET Balance = Balance * 0.99 
        WHERE AccountID = v_acc_id;
    END LOOP;
    
    SET SQL_SAFE_UPDATES = 1;
    CLOSE acc_cursor;
    SELECT 'Annual fee applied to all accounts successfully.' AS Status;
END //
DELIMITER ;

-- 2. Commands to run and test
CALL ApplyAnnualFee();
SELECT * FROM Accounts;