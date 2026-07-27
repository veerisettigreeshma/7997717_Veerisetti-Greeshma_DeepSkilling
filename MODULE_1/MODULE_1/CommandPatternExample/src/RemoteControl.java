public class RemoteControl {
    private Command command; // Holds a reference to a Command [cite: 137]

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            command.execute(); // Invokes the execution transparently [cite: 137]
        } else {
            System.out.println("No command assigned to this slot.");
        }
    }
}