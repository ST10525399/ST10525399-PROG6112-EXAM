package gardenserviceapp;

/**
 * Prints the formatted garden service customer report to the console.
 */
public class PrintGardenService {

    public void printTotalCustomers(int total) {
        System.out.println("TOTAL CUSTOMERS: " + total);
    }

    public void printAverageCustomers(double average) {
        System.out.println("AVERAGE CUSTOMERS: " + Math.round(average));
    }

    public void printMostCustomersByMonth(String month) {
        System.out.println("MOST CUSTOMERS BY MONTH: " + month);
    }

    public void printReport(IGardenService service) {
        System.out.println("GARDEN SERVICE REPORT - 2026");
        System.out.println("**************************************************");
        printTotalCustomers(service.GetTotalCustomers());
        printAverageCustomers(service.GetAverageCustomers());
        printMostCustomersByMonth(service.GetMostCustomersByMonth());
    }
}