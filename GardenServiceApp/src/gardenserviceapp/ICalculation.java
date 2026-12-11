package gardenserviceapp;

/**
 * Interface defining calculation methods for garden service billing.
 */
public interface ICalculation {
    double GetVat();
    double GetDiscount();
    double GetTotal();
}