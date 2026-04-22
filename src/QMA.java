public class QMA {

    // Inner class to represent Feet measurement
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;
            if (getClass() != obj.getClass()) return false;
            Feet feet = (Feet) obj;
            return Double.compare(feet.value, this.value) == 0;
        }
    }

    // Inner class to represent Inches measurement
    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;
            if (getClass() != obj.getClass()) return false;
            Inches inches = (Inches) obj;
            return Double.compare(inches.value, this.value) == 0;
        }
    }

    // Define a static method to demonstrate Feet equality check
    public static void demonstrateFeetEquality() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);
        System.out.println("Feet Input: " + feet1.value + " ft and " + feet2.value + " ft");
        boolean areEqual = feet1.equals(feet2);
        System.out.println("Feet Output: Equal (" + areEqual + ")");
    }

    // Defining a static method to demonstrate Inches equality check
    public static void demonstrateInchesEquality() {
        Inches inches1 = new Inches(1.0);
        Inches inches2 = new Inches(1.0);
        System.out.println("Inches Input: " + inches1.value + " in and " + inches2.value + " in");
        boolean areEqual = inches1.equals(inches2);
        System.out.println("Inches Output: Equal (" + areEqual + ")");
    }

    // Main method to demonstrate Inches equality check
    public static void main(String[] args) {
        demonstrateFeetEquality();
        System.out.println("-------------------------");
        demonstrateInchesEquality();
    }
}