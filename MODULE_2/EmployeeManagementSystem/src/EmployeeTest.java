public class EmployeeTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Employee Management System ---\n");

        // Initializing management system with a capacity limit of 5 slots
        EmployeeManager em = new EmployeeManager(5);

        // 1. Testing Add Operation
        em.addEmployee(new Employee("E001", "Greeshma", "Software Developer", 75000.00));
        em.addEmployee(new Employee("E002", "Rohit", "Data Analyst", 60000.00));
        em.addEmployee(new Employee("E003", "Suresh", "QA Engineer", 55000.00));

        // 2. Testing Traverse Operation
        em.traverseEmployees();

        // 3. Testing Search Operation
        System.out.println("Searching for Employee ID: E001...");
        Employee searched = em.searchEmployee("E001");
        if (searched != null) {
            System.out.println("Found Record -> " + searched);
        } else {
            System.out.println("Record not found.");
        }

        // 4. Testing Delete Operation
        System.out.println("\nDeleting Employee ID: E002...");
        em.deleteEmployee("E002");

        // Verify the layout gap shift via traversal
        em.traverseEmployees();
    }
}