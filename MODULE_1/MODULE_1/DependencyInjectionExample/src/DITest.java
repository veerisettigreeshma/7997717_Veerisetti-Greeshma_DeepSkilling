public class DITest {
    public static void main(String[] args) {
        System.out.println("--- Testing Dependency Injection Pattern ---\n");

        // 1. Manually instantiate the concrete dependency layer
        CustomerRepository repoInstance = new CustomerRepositoryImpl();

        // 2. Inject the repository instance directly into the constructor of the service
        CustomerService service = new CustomerService(repoInstance);

        // 3. Run a query using the fully injected service object
        System.out.println("--- Querying Customer ID: CUST-101 ---");
        service.showCustomerDetails("CUST-101");
    }
}