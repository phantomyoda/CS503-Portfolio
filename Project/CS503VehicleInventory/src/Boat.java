// A boat in the vehicle inventory.
// Boat extends Vehicle, inheriting the shared id, name, price, and
// in-stock fields, and adds the hull size that only applies to boats.
public class Boat extends Vehicle {

    // Size of the boat's hull.
    private double hullSize;

    // Create a boat with the given data.
    public Boat(int id, String name, double price, boolean inStock,
            double hullSize) {
        super(id, name, price, inStock);
        this.hullSize = hullSize;
    }

    // Set the hull size.
    public void setHullSize(double hullSize) {
        this.hullSize = hullSize;
    }

    // Return the hull size.
    public double getHullSize() {
        return hullSize;
    }
}
