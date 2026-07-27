USE BankingSystem;

-- Clear out any old versions
DROP FUNCTION IF EXISTS CalculateMonthlyInstallment;

DELIMITER //

CREATE FUNCTION CalculateMonthlyInstallment(
    p_loan_amount DECIMAL(15,2),
    p_interest_rate DECIMAL(5,2),
    p_duration_years INT
) 
RETURNS DECIMAL(15,2)
DETERMINISTIC
BEGIN
    DECLARE v_monthly_installment DECIMAL(15,2);
    DECLARE v_total_months INT;
    
    -- 1. Convert the total years of the loan into total months
    SET v_total_months = p_duration_years * 12;
    
    -- 2. Apply a basic flat interest formula: (Principal + Total Interest Amount) / Total Months
    SET v_monthly_installment = (p_loan_amount + (p_loan_amount * (p_interest_rate / 100))) / v_total_months;
    
    RETURN v_monthly_installment;
END //

DELIMITER ;
-- Test a $5,000 loan, with 5% interest rate, over a duration of 5 years
SELECT CalculateMonthlyInstallment(5000.00, 5.00, 5) AS MonthlyInstallmentPayment;