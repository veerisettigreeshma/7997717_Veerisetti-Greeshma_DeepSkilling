public class Forecasting {

    // 1. Plain Recursive Approach
    // Time Complexity: O(N) where N is the number of years
    public static double calculateFutureValue(double presentValue, double growthRate, int years) {
        // Base Case: If years is 0, the value hasn't grown yet
        if (years == 0) {
            return presentValue;
        }
        // Recursive Case: Value next year is (current value * (1 + rate)) calculated recursively
        return calculateFutureValue(presentValue * (1 + growthRate), growthRate, years - 1);
    }

    // 2. Iterative/Memoized Optimization Alternative
    // Avoids call-stack overhead for massive year periods
    public static double calculateFutureValueOptimized(double presentValue, double growthRate, int years) {
        double futureValue = presentValue;
        for (int i = 0; i < years; i++) {
            futureValue *= (1 + growthRate);
        }
        return futureValue;
    }
}