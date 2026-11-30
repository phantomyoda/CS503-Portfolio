// Abstract base class for every vehicle in the inventory.
// Vehicle holds the data shared by all vehicle types: id, name, price,
// and in-stock status. It also declares the accessors every subclass
// inherits. It is abstract because a vehicle in this system is always
// a specific type: a Boat, a Car, or a Plane.
public abstract class Vehicle {

    // Unique identifier for the vehicle.
    private int id;

    // Display name of the vehicle (for example, "Audi A5").
    private String name;

    // Selling price of the vehicle.
    private double price;

    // Whether the vehicle is currently in stock.
    private boolean inStock;

    // Create a vehicle with the given identifying data.
    public Vehicle(int id, String name, double price, boolean inStock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    // Set the vehicle id.
    public void setId(int id) {
        this.id = id;
    }

    // Set the vehicle name.
    public void setName(String name) {
        this.name = name;
    }

    // Set the vehicle price.
    public void setPrice(double price) {
        this.price = price;
    }

    // Set whether the vehicle is in stock.
    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    // Return the vehicle id.
    public int getId() {
        return id;
    }

    // Return the vehicle name.
    public String getName() {
        return name;
    }

    // Return the vehicle price.
    public double getPrice() {
        return price;
    }

    // Return whether the vehicle is in stock.
    public boolean isInStock() {
        return inStock;
    }
}
