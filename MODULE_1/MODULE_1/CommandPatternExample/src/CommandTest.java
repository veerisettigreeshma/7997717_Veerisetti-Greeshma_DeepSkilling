public class CommandTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Command Pattern ---\n");

        // 1. Create the Receiver object 
        Light livingRoomLight = new Light();

        // 2. Create the Command objects and pass the receiver to them 
        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);

        // 3. Create the Invoker (Remote Control) 
        RemoteControl remote = new RemoteControl();

        // Turn the light ON [cite: 141]
        System.out.println("--- Pressing Turn On Button ---");
        remote.setCommand(lightOn);
        remote.pressButton();

        // Turn the light OFF [cite: 141]
        System.out.println("\n--- Pressing Turn Off Button ---");
        remote.setCommand(lightOff);
        remote.pressButton();
    }
}