public class CustomerService {
    // Reference to the interface, NOT the concrete class implementation
    private final CustomerRepository repository;

    // The dependency is injected right through this constructor
    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public void showCustomerDetails(String id) {
        String customerName = repository.findCustomerById(id);
        System.out.println("Processing business logic rules...");
        System.out.println("Customer Profile Retrieved: " + customerName);
    }
}