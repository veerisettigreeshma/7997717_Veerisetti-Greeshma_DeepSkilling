public class FactoryTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Factory Method Pattern ---");

        // Create the factory instance [cite: 30]
        DocumentFactory factory = new ConcreteDocumentFactory();

        // Request a Word document from the factory [cite: 30]
        Document doc1 = factory.createDocument("WORD");
        doc1.open();

        // Request a PDF document from the factory [cite: 30]
        Document doc2 = factory.createDocument("PDF");
        doc2.open();
    }
}