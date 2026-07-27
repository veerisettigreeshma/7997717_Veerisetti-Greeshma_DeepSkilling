public class ForecastTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Financial Forecasting Application ---\n");

        double initialInvestment = 10000.00; // Starting capital: ₹10,000
        double annualGrowthRate = 0.08;      // Growth rate: 8% per year
        int forecastYears = 5;                // Projecting out for 5 years

        System.out.println("Initial Capital: ₹" + initialInvestment);
        System.out.println("Expected Growth Rate: " + (annualGrowthRate * 100) + "% per year");
        System.out.println("Forecast Horizon: " + forecastYears + " years\n");

        // Execute Recursive calculation
        System.out.println("--- Executing Recursive Forecasting Model ---");
        double recursiveResult = Forecasting.calculateFutureValue(initialInvestment, annualGrowthRate, forecastYears);
        System.out.printf("Predicted Future Value: ₹%.2f\n", recursiveResult);

        // Execute Optimized calculation to verify consistency
        System.out.println("\n--- Executing Optimized Iterative Model ---");
        double optimizedResult = Forecasting.calculateFutureValueOptimized(initialInvestment, annualGrowthRate, forecastYears);
        System.out.printf("Predicted Future Value: ₹%.2f\n", optimizedResult);
    }
}