# VeerisettiGreeeshma_deepskilling
# module 3
# Banking Database System - PL/SQL & Automation Lab

This repository contains the complete implementation of a banking database system backend built using MySQL. The project showcases standard database engineering practices including Stored Procedures, Functions, Cursors, Error Handling, and Automated Triggers.
---
## 🛠️ Database Connection Configurations
To replicate and test this database architecture locally, configure your database connection client (such as MySQL Workbench) with the following credentials for easy verification:
| Parameter | Configuration Value |
| :--- | :--- |
| **Connection Name** | Local MYSQL |
| **Hostname** | localhost (or 127.0.0.1) |
| **Username** | root |
| **Password** | root@123 |
---
## 📂 Repository Contents
* **Exercise 2: Error Handling & Data Integrity**
    * `SafeTransferFunds`: Atomic transfers with transaction rollbacks (`ROLLBACK`) on failure.
    * `UpdateSalary`: Custom business logic warnings using `SIGNAL SQLSTATE '45000'`.
    * `AddNewCustomer`: Key constraint isolation utilizing `DECLARE CONTINUE HANDLER FOR 1062`.
* **Exercise 3: Stored Procedures**
    * Bulk interest calculations, departmental dynamic bonus distributions, and automated balance operations.
* **Exercise 4: User-Defined Functions (UDFs)**
    * Deterministic age computing, flat loan installment modeling, and fast lookup boolean validations.
* **Exercise 5: Automated Database Triggers**
    * `BEFORE` and `AFTER` mutation triggers managing automated log audit trail generations and state validation.
* **Exercise 6: Cursor Implementations**
    * Procedural row-by-row data feeds via custom loop execution frameworks.
* **Exercise 7: Module Naming Packages**
    * Clean domain architecture grouping via naming container rules across Staff, Customers, and Accounts management spaces.
---
## 🚀 How to Run Locally

1. Open **MySQL Workbench** and establish a new connection using the **Local MYSQL** parameters listed above.
2. Clone this repository or copy the code from the exercise scripts.
3. Execute the database initialization schema script to create the structural tables (`BankingSystem`, `Accounts`, `Employees`, `Customers`, `Transactions`, `Loans`).
4. Run individual exercise script files block-by-block to compile the backend logic, then run the supplied test commands to review state updates.
