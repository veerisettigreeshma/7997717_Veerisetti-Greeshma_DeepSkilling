public class ProxyImage implements Image {
    private RealImage realImage; // Holds a reference to the real object [cite: 90]
    private String fileName;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
        // Notice: We DO NOT load the image inside the constructor! 
    }

    @Override
    public void display() {
        // Caching & Lazy Initialization: Load only if it hasn't been created yet 
        if (realImage == null) {
            realImage = new RealImage(fileName); 
        } else {
            System.out.println("[CACHE HIT] Reusing already loaded image metadata.");
        }
        realImage.display();
    }
}