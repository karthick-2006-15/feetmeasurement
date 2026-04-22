public class QuantityMeasurementAppTest {

    // Inner class representing Feet measurement
    static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        // Override equals method
        @Override
        public boolean equals(Object obj) {
            // Step 1: Check same reference
            if (this == obj) return true;

            // Step 2: Check null or different class
            if (obj == null || getClass() != obj.getClass()) return false;

            // Step 3: Cast safely
            Feet other = (Feet) obj;

            // Step 4: Compare using Double.compare
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Main method to test functionality
    public static void main(String[] args) {
        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);

        boolean result = f1.equals(f2);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + result + ")");
    }
}