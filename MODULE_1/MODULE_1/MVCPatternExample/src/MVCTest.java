public class MVCTest {
    public static void main(String[] args) {
        System.out.println("--- Testing MVC Pattern ---\n");

        // 1. Fetch/Generate student data from model layer
        Student model = retrieveStudentFromDatabase();

        // 2. Create the view layout layer
        StudentView view = new StudentView();

        // 3. Link model and view inside the controller
        StudentController controller = new StudentController(model, view);

        // Display current initialized values
        System.out.println("Initial State:");
        controller.updateView();

        // Update values using the controller API layers
        System.out.println("\nUpdating model details via Controller...");
        controller.setStudentGrade("A+");
        controller.setStudentName("Veerisetti Greeshma");

        // Display modified details instantly
        System.out.println("\nUpdated State:");
        controller.updateView();
    }

    private static Student retrieveStudentFromDatabase() {
        Student student = new Student();
        student.setName("Greeshma V");
        student.setId("STU1024");
        student.setGrade("A");
        return student;
    }
}