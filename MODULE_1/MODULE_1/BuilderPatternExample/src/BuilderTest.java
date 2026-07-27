public class BuilderTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Builder Pattern ---\n");

        // Building a powerful Gaming Computer with all options
        Computer gamingPC = new Computer.Builder("Intel i9", "32GB", "2TB NVMe SSD")
                                .setGraphicsCard(true)
                                .setBluetooth(true)
                                .build();

        // Building a standard Office Computer without optional parts
        Computer officePC = new Computer.Builder("Intel i3", "8GB", "512GB SSD")
                                .build();

        // Print configurations to verify 
        System.out.println("--- Gaming PC ---");
        System.out.println(gamingPC);

        System.out.println("--- Office PC ---");
        System.out.println(officePC);
    }
}