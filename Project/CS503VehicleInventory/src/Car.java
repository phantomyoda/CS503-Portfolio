// A car in the vehicle inventory.
// Car extends Vehicle, inheriting the shared id, name, price, and
// in-stock fields, and adds the all-wheel-drive flag that only applies
// to cars.
public class Car extends Vehicle {

    // Whether the car has all-wheel drive.
    private boolean awd;

    // Create a car with the given data.
    public Car(int id, String name, double price, boolean inStock,
            boolean awd) {
        super(id, name, price, inStock);
        this.awd = awd;
    }

    // Set whether the car has all-wheel drive.
    public void setAwd(boolean awd) {
        this.awd = awd;
    }

    // Return whether the car has all-wheel drive.
    public boolean isAwd() {
        return awd;
    }
}
