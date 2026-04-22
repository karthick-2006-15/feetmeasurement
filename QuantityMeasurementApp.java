public class QuantityMeasurementApp {

    // ===== ENUM =====
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toFeet(double value) {
            return value * toFeet;
        }

        public double fromFeet(double feetValue) {
            return feetValue / toFeet;
        }
    }

    // ===== QUANTITY CLASS =====
    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null)
                throw new IllegalArgumentException("Unit cannot be null");
            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid number");

            this.value = value;
            this.unit = unit;
        }

        private double toBaseUnit() {
            return unit.toFeet(value);
        }

        // ===== CONVERT METHOD =====
        public static double convert(double value,
                                     LengthUnit source,
                                     LengthUnit target) {

            if (source == null || target == null)
                throw new IllegalArgumentException("Unit cannot be null");

            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid number");

            // Step 1: convert to feet (base)
            double base = source.toFeet(value);

            // Step 2: convert to target
            return target.fromFeet(base);
        }

        // ===== INSTANCE METHOD =====
        public QuantityLength convertTo(LengthUnit target) {
            double converted = convert(this.value, this.unit, target);
            return new QuantityLength(converted, target);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;
            return Double.compare(this.toBaseUnit(), other.toBaseUnit()) == 0;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // ===== DEMO METHODS =====
    public static void demonstrateLengthConversion(double value,
                                                   LengthUnit from,
                                                   LengthUnit to) {
        double result = QuantityLength.convert(value, from, to);
        System.out.println("convert(" + value + ", " + from + ", " + to + ") = " + result);
    }

    public static void demonstrateLengthConversion(QuantityLength q,
                                                   LengthUnit to) {
        System.out.println(q + " → " + q.convertTo(to));
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH);     // 12
        demonstrateLengthConversion(3.0, LengthUnit.YARDS, LengthUnit.FEET);    // 9
        demonstrateLengthConversion(36.0, LengthUnit.INCH, LengthUnit.YARDS);   // 1
        demonstrateLengthConversion(1.0, LengthUnit.CENTIMETERS, LengthUnit.INCH);

        QuantityLength q = new QuantityLength(2.0, LengthUnit.YARDS);
        demonstrateLengthConversion(q, LengthUnit.INCH);
    }
}