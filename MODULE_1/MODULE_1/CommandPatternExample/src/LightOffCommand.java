public class LightOffCommand implements Command {
    private Light light; // Reference to the receiver 

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff(); // Delegates the action to the receiver object [cite: 139]
    }
}