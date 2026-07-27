public class CustomerRepositoryImpl implements CustomerRepository {
    @Override
    public String findCustomerById(String id) {
        // Simulating a database lookup match
        if ("CUST-101".equalsIgnoreCase(id)) {
            return "Veerisetti Greeshma (Premium Member)";
        }
        return "Customer Not Found";
    }
}