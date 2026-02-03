package com.apps.quantitymeasurement;

/**
 * UC1: Feet measurement equality - nested class version
 */
public class QuantityMeasurementApp {

    // Keep Feet class INSIDE the outer class braces
    public static final class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;          // same reference
            if (obj == null) return false;          // null check
            if (getClass() != obj.getClass()) return false; // type check

            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0; // numeric comparison
        }

        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }

        @Override
        public String toString() {
            return value + " ft";
        }
    }

    // Optional manual demo
    public static void main(String[] args) {
        Feet a = new Feet(1.0);
        Feet b = new Feet(1.0);
        System.out.println("Are equal? " + a.equals(b)); // true
    }
}