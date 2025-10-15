public class ProductManager {
    public static void main(String[] args) {
        System.out.println("ProductManager ready.");
    }
    public double calculateDiscount(double price, double ratePercent) {
        return price * (1 - ratePercent / 100.0);
    }
}
