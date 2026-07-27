public class Computer {
    // Attributes of the Computer [cite: 39]
    private final String CPU;
    private final String RAM;
    private final String Storage;
    private final boolean hasGraphicsCard; // Optional
    private final boolean hasBluetooth;    // Optional

    // Private constructor so Computer can only be created via the Builder [cite: 44]
    private Computer(Builder builder) {
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
        this.Storage = builder.Storage;
        this.hasGraphicsCard = builder.hasGraphicsCard;
        this.hasBluetooth = builder.hasBluetooth;
    }

    // Getters to read the attributes
    public String getCPU() { return CPU; }
    public String getRAM() { return RAM; }
    public String getStorage() { return Storage; }
    public boolean isHasGraphicsCard() { return hasGraphicsCard; }
    public boolean isHasBluetooth() { return hasBluetooth; }

    @Override
    public String toString() {
        return "Computer Configuration:\n" +
               "- CPU: " + CPU + "\n" +
               "- RAM: " + RAM + "\n" +
               "- Storage: " + Storage + "\n" +
               "- Graphics Card: " + (hasGraphicsCard ? "Yes" : "No") + "\n" +
               "- Bluetooth: " + (hasBluetooth ? "Yes" : "No") + "\n";
    }

    // Static nested Builder class [cite: 41]
    public static class Builder {
        // Required parameters
        private final String CPU;
        private final String RAM;
        private final String Storage;

        // Optional parameters - initialized to default values
        private boolean hasGraphicsCard = false;
        private boolean hasBluetooth = false;

        // Constructor for the Builder requiring the core attributes
        public Builder(String CPU, String RAM, String Storage) {
            this.CPU = CPU;
            this.RAM = RAM;
            this.Storage = Storage;
        }

        // Methods to set optional attributes that return 'this' for chaining [cite: 41]
        public Builder setGraphicsCard(boolean hasGraphicsCard) {
            this.hasGraphicsCard = hasGraphicsCard;
            return this;
        }

        public Builder setBluetooth(boolean hasBluetooth) {
            this.hasBluetooth = hasBluetooth;
            return this;
        }

        // The build() method that returns the final Computer instance [cite: 42]
        public Computer build() {
            return new Computer(this);
        }
    }
}