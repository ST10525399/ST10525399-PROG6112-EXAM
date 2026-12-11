package gardenserviceapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests verifying total customers and peak month calculation in GardenService.
 */
public class GardenServiceTest {

    private GardenService service;

    @Before
    public void setUp() {
        String[] months = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE"};
        int[][] customerData = {
            {90},
            {15},
            {50},
            {25},
            {55},
            {91}
        };
        service = new GardenService(months, customerData);
    }

    @Test
    public void GetTotalCustomers_ReturnsCorrectValue() {
        assertEquals(326, service.GetTotalCustomers());
    }

    @Test
    public void GetMostCustomersByMonth_ReturnsCorrectValue() {
        assertEquals("JUNE", service.GetMostCustomersByMonth());
    }
}