public class ThreeByte {
    private int value;


    private static final int MIN_VALUE = -8388608; 
    private static final int MAX_VALUE = 8388607; 

    public ThreeByte(int value) {
        if (value < MIN_VALUE || value > MAX_VALUE) {
            throw new IllegalArgumentException("Value out of range for a 3-byte signed integer.");
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }
    @Override
    public String toString() {
        return String.format("ThreeByte value: %d", value);
    }

    // Main method for testing the ThreeByte class
    public static void main(String[] args) {
        try {
            ThreeByte num1 = new ThreeByte(5000000);
            System.out.println(num1); 

            ThreeByte num2 = new ThreeByte(-9000000);
            System.out.println(num2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); 
        }
    }
}
