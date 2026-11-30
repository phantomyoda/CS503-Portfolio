// A plane in the vehicle inventory.
// Plane extends Vehicle, inheriting the shared id, name, price, and
// in-stock fields, and adds the twin-engine flag that only applies to
// planes.
public class Plane extends Vehicle {

    // Whether the plane has twin engines.
    private boolean twinEngine;

    // Create a plane with the given data.
    public Plane(int id, String name, double price, boolean inStock,
            boolean twinEngine) {
        super(id, name, price, inStock);
        this.twinEngine = twinEngine;
    }

    // Set whether the plane has twin engines.
    public void setTwinEngine(boolean twinEngine) {
        this.twinEngine = twinEngine;
    }

    // Return whether the plane has twin engines.
    public boolean isTwinEngine() {
        return twinEngine;
    }
}
