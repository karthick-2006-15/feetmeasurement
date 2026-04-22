public class QuantityMeasurementApp {

    // ===== ENUM (UPDATED) =====
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARDS(3.0),                  // 1 yard = 3 feet
        CENTIMETERS(0.0328084);      // 1 cm = 0.0328084 feet

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toFeet(double value) {
            return value * toFeet;
        }
    }

    // ===== SAME CLASS (NO CHANGE) =====
    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        private double toBaseUnit() {
            return unit.toFeet(value);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;
            return Double.compare(this.toBaseUnit(), other.toBaseUnit()) == 0;
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        var yardToFeet = new QuantityLength(1.0, LengthUnit.YARDS);
        var feet = new QuantityLength(3.0, LengthUnit.FEET);

        var yardToInch = new QuantityLength(1.0, LengthUnit.YARDS);
        var inch = new QuantityLength(36.0, LengthUnit.INCH);

        var cmToInch = new QuantityLength(1.0, LengthUnit.CENTIMETERS);
        var inchVal = new QuantityLength(0.393701, LengthUnit.INCH);

        System.out.println("1 yard == 3 feet: " + yardToFeet.equals(feet));
        System.out.println("1 yard == 36 inch: " + yardToInch.equals(inch));
        System.out.println("1 cm == 0.393701 inch: " + cmToInch.equals(inchVal));
    }
}