public class ExceptionThrower {
    // This method intentionally throws an error if the input is negative
    public void throwException(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number cannot be negative!");
        }
    }
}