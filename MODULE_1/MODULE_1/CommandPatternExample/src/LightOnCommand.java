public class LightOnCommand implements Command {
    private Light light; // Reference to the receiver 

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn(); // Delegates the action to the receiver object [cite: 139]
    }
}