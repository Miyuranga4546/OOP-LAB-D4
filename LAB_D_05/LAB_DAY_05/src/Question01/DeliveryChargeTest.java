package Question01;

public class DeliveryChargeTest {
    
    public static void main(String[] args) {
        DeliveryChargeCalculator calculator = new DeliveryChargeCalculator();
        double base = 1000.0; 

        System.out.println("--- Delivery Charge Estimates ---");
        System.out.println("1. Standard Delivery: Rs. " + calculator.calculateCharge(base));
        System.out.println("2. Distance Delivery (12km): Rs. " + calculator.calculateCharge(base, 12.0));
        System.out.println("3. Heavy Delivery (12km, 4.5kg): Rs. " + calculator.calculateCharge(base, 12.0, 4.5));
        System.out.println("4. Express Delivery: Rs. " + calculator.calculateCharge(base, true));
    }
}