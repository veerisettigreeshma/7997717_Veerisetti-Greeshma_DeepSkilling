public class EmployeeManager {
    private Employee[] employees;
    private int count; // Tracks the actual number of employees added

    public EmployeeManager(int capacity) {
        this.employees = new Employee[capacity]; // Fixed size array initialization
        this.count = 0;
    }

    // 1. Add Employee
    public void addEmployee(Employee emp) {
        if (count >= employees.length) {
            System.out.println("Error: Cannot add employee. System capacity full!");
            return;
        }
        employees[count] = emp;
        count++;
        System.out.println("Added Employee: " + emp.getName());
    }

    // 2. Search Employee by ID
    public Employee searchEmployee(String employeeId) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                return employees[i];
            }
        }
        return null;
    }

    // 3. Traverse and Display All Employees
    public void traverseEmployees() {
        if (count == 0) {
            System.out.println("No records found in the system.");
            return;
        }
        System.out.println("\n--- Employee Records Directory ---");
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i]);
        }
        System.out.println("-----------------------------------\n");
    }

    // 4. Delete Employee by ID
    public void deleteEmployee(String employeeId) {
        int indexToDelete = -1;

        // Search for the employee's position
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                indexToDelete = i;
                break;
            }
        }

        if (indexToDelete == -1) {
            System.out.println("Employee ID " + employeeId + " not found to delete.");
            return;
        }

        String removedName = employees[indexToDelete].getName();

        // Shift all subsequent elements to the left to close the gap
        for (int i = indexToDelete; i < count - 1; i++) {
            employees[i] = employees[i + 1];
        }

        employees[count - 1] = null; // Clear out the duplicate entry at the end
        count--;
        System.out.println("Successfully deleted employee: " + removedName);
    }
}