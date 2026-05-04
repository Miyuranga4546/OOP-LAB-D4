package Question01;

public class DeliveryChargeCalculator {

    // Fixed rates defined by the delivery company
    private static final double DISTANCE_CHARGE_PER_KM = 100.0;
    private static final double WEIGHT_CHARGE_PER_KG = 50.0;
    private static final double EXPRESS_DELIVERY_CHARGE = 500.0;

    // Part A: Returns only the base charge
    public double calculateCharge(double baseCharge) {
        return baseCharge;
    }

    // Part A: Returns base charge plus distance charge
    public double calculateCharge(double baseCharge, double distanceKm) {
        return baseCharge + (distanceKm * DISTANCE_CHARGE_PER_KM);
    }

    // Part B: Returns base charge plus distance and weight charges
    public double calculateCharge(double baseCharge, double distanceKm, double weightKg) {
        return baseCharge + (distanceKm * DISTANCE_CHARGE_PER_KM) + (weightKg * WEIGHT_CHARGE_PER_KG);
    }

    // Part B: Adds extra charge only if express delivery is selected
    public double calculateCharge(double baseCharge, boolean expressDelivery) {
        if (expressDelivery) {
            return baseCharge + EXPRESS_DELIVERY_CHARGE;
        }
        return baseCharge;
    }
}