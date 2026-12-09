package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {
    @Test
    void addReturnsTheSum() {
        assertEquals(5, Calculator.add(2, 3));
    }

    @Test
    void subtractReturnsTheDifference() {
        assertEquals(4, Calculator.subtract(7, 3));
        assertEquals(-4, Calculator.subtract(3, 7));
    }
}
