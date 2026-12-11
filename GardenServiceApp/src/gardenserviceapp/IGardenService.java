package gardenserviceapp;

/**
 * Interface defining contract methods for garden service customer statistics.
 */
public interface IGardenService {
    int GetTotalCustomers();
    double GetAverageCustomers();
    String GetMostCustomersByMonth();
}