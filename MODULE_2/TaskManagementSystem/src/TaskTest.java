public class TaskTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Task Management System ---\n");

        TaskLinkedList taskList = new TaskLinkedList();

        // 1. Testing Add Operation
        taskList.addTask(new Task("T01", "Complete Documentation", "In Progress"));
        taskList.addTask(new Task("T02", "Review Code Base", "Pending"));
        taskList.addTask(new Task("T03", "Deploy to Staging", "Pending"));

        // 2. Testing Traverse Operation
        taskList.traverseTasks();

        // 3. Testing Search Operation
        System.out.println("Searching for Task ID: T02...");
        Task searchResult = taskList.searchTask("T02");
        if (searchResult != null) {
            System.out.println("Found -> " + searchResult);
        } else {
            System.out.println("Task not found.");
        }

        // 4. Testing Delete Operation
        System.out.println("\nDeleting Task ID: T02...");
        taskList.deleteTask("T02");

        // Verify deletions via traversal
        taskList.traverseTasks();
    }
}