public class RealImage implements Image {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromRemoteServer(); // Simulates a heavy network operation [cite: 88]
    }

    private void loadFromRemoteServer() {
        System.out.println("Connecting to remote server... Loading image: " + fileName);
        try {
            Thread.sleep(1500); // Simulate network delay (1.5 seconds)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
}