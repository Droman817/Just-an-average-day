package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberCalculatorTest {

    NumberCalculator calculator = new NumberCalculator();

    int[] nums = {2, 4, 6, 8, 10};

    @Test
    void testMaximumForLoop() {
        assertEquals(10, calculator.maximumUsingForLoop(nums));
    }

    @Test
    void testMinimumForLoop() {
        assertEquals(2, calculator.minimumUsingForLoop(nums));
    }

    @Test
    void testSumForLoop() {
        assertEquals(30, calculator.sumUsingForLoop(nums));
    }

    @Test
    void testAverageForLoop() {
        assertEquals(6, calculator.averageUsingForLoop(nums));
    }

    @Test
    void testMaximumStream() {
        assertEquals(10, calculator.maximumUsingStream(nums));
    }

    @Test
    void testMinimumStream() {
        assertEquals(2, calculator.minimumUsingStream(nums));
    }

    @Test
    void testSumStream() {
        assertEquals(30, calculator.sumUsingStream(nums));
    }

    @Test
    void testAverageStream() {
        assertEquals(6, calculator.averageUsingStream(nums));
    }
}