package com.interest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleInterestTest {
    SimpleInterest si = new SimpleInterest();

    @Test
    public void testCalculateInterest() {
        assertEquals(1000.0, si.calculateInterest(10000, 5, 2), 0.001);
    }

    @Test
    public void testCalculateTotalAmount() {
        assertEquals(11000.0, si.calculateTotalAmount(10000, 5, 2), 0.001);
    }

    @Test
    public void testNegativeInputThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            si.calculateInterest(-5000, 5, 2);
        });
    }
}
