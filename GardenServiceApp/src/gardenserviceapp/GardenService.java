package gardenserviceapp;

/**
 * Calculates total, average, and peak month customer data using arrays.
 */
public class GardenService implements IGardenService {

    private final String[] months;
    private final int[][] customerData;

    public GardenService(String[] months, int[][] customerData) {
        this.months = months;
        this.customerData = customerData;
    }

    @Override
    public int GetTotalCustomers() {
        int total = 0;
        // Sum all customer entries across the 2D array
        for (int row = 0; row < customerData.length; row++) {
            for (int col = 0; col < customerData[row].length; col++) {
                total += customerData[row][col];
            }
        }
        return total;
    }

    @Override
    public double GetAverageCustomers() {
        if (months == null || months.length == 0) {
            return 0.0;
        }
        return (double) GetTotalCustomers() / months.length;
    }

    @Override
    public String GetMostCustomersByMonth() {
        if (months == null || months.length == 0 || customerData == null || customerData.length == 0) {
            return "";
        }

        int maxCustomers = customerData[0][0];
        int maxIndex = 0;

        // Compare each month's count to find the highest volume
        for (int i = 1; i < customerData.length && i < months.length; i++) {
            if (customerData[i][0] > maxCustomers) {
                maxCustomers = customerData[i][0];
                maxIndex = i;
            }
        }
        return months[maxIndex];
    }

    public String[] getMonths() {
        return months;
    }

    public int[][] getCustomerData() {
        return customerData;
    }
}