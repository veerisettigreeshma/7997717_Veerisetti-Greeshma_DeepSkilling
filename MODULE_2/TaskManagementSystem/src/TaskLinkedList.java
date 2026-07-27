public class TaskLinkedList {
    
    // Internal Node class representing each element in the linked list
    private static class Node {
        Task task;
        Node next;

        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    private Node head; // Points to the first node in the list

    // 1. Add Task at the end of the list
    public void addTask(Task task) {
        Node newNode = new Node(task);
        
        if (head == null) {
            head = newNode; // If list is empty, make new node the head
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next; // Traverse to the last node
            }
            current.next = newNode; // Link the last node to the new node
        }
        System.out.println("Added Task: " + task.getTaskName());
    }

    // 2. Search Task by ID
    public Task searchTask(String taskId) {
        Node current = head;
        while (current != null) {
            if (current.task.getTaskId().equalsIgnoreCase(taskId)) {
                return current.task; // Found
            }
            current = current.next;
        }
        return null; // Not found
    }

    // 3. Traverse and Display All Tasks
    public void traverseTasks() {
        if (head == null) {
            System.out.println("No tasks currently in the system.");
            return;
        }
        System.out.println("\n--- Task Management List ---");
        Node current = head;
        while (current != null) {
            System.out.println(current.task);
            current = current.next;
        }
        System.out.println("----------------------------\n");
    }

    // 4. Delete Task by ID
    public void deleteTask(String taskId) {
        if (head == null) {
            System.out.println("List is empty. Cannot delete.");
            return;
        }

        // Case A: The task to delete is the first (head) node
        if (head.task.getTaskId().equalsIgnoreCase(taskId)) {
            System.out.println("Deleted Task: " + head.task.getTaskName());
            head = head.next; // Shift head reference to the next node
            return;
        }

        // Case B: Search for the task in subsequent nodes
        Node current = head;
        while (current.next != null) {
            if (current.next.task.getTaskId().equalsIgnoreCase(taskId)) {
                System.out.println("Deleted Task: " + current.next.task.getTaskName());
                current.next = current.next.next; // Bypass the node to delete it
                return;
            }
            current = current.next;
        }

        System.out.println("Task ID " + taskId + " not found to delete.");
    }
}