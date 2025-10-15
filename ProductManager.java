public class ProductManager {
    public static void main(String[] args) {
        System.out.println("ProductManager ready.");
    }

    /**
     * Calculates the discounted price given an original price and a discount rate
     * in percent. 
     */

    public double calculateDiscount(double price, double ratePercent) {
        return price * (1 - ratePercent / 100.0);
    }
}
