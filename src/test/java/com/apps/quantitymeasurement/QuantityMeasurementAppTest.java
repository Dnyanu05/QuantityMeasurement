package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // 1) Same value -> true
    @Test
    public void testFeetEquality_SameValue() {
        QuantityMeasurementApp.Feet a = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet b = new QuantityMeasurementApp.Feet(1.0);
        assertTrue(a.equals(b), "1.0 ft should equal 1.0 ft");
    }

    // 2) Different value -> false
    @Test
    public void testFeetEquality_DifferentValue() {
        QuantityMeasurementApp.Feet a = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet b = new QuantityMeasurementApp.Feet(2.0);
        assertFalse(a.equals(b), "1.0 ft should NOT equal 2.0 ft");
    }

    // 3) Null comparison -> false
    @Test
    public void testFeetEquality_NullComparison() {
        QuantityMeasurementApp.Feet a = new QuantityMeasurementApp.Feet(1.0);
        assertFalse(a.equals(null), "Feet should not be equal to null");
    }

    // 4) Different class -> false
    @Test
    public void testFeetEquality_DifferentClass() {
        QuantityMeasurementApp.Feet a = new QuantityMeasurementApp.Feet(1.0);
        String other = "1.0 ft";
        assertFalse(a.equals(other), "Feet should not equal a String");
    }

    // 5) Same reference -> true
    @Test
    public void testFeetEquality_SameReference() {
        QuantityMeasurementApp.Feet a = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet same = a;
        assertTrue(a.equals(same), "Same reference must be equal");
    }
}