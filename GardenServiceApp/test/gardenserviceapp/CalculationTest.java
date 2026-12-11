package gardenserviceapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Calculation discount and total logic.
 */
public class CalculationTest {

    private Calculation calculation;

    @Before
    public void setUp() {
        calculation = new Calculation(1000.0);
    }

    @Test
    public void GetDiscount_WithValidData_ReturnsCorrectValue() {
        assertEquals(50.0, calculation.GetDiscount(), 0.001);
    }

    @Test
    public void GetTotal_WithValidData_ReturnsCorrectValue() {
        assertEquals(1100.0, calculation.GetTotal(), 0.001);
    }
}