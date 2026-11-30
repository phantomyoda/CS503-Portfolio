import java.util.List;

// Data-access contract for the vehicle inventory.
// The controller works against this interface, so the storage
// mechanism (currently an in-memory list) can be replaced without
// changing the controller or the view. This is the DAO pattern.
public interface VehicleInventoryDao {

    // Return every vehicle currently in the inventory.
    List<Vehicle> getAllVehicles();

    // Add a vehicle to the inventory.
    void addVehicle(Vehicle vehicle);

    // Find the vehicle with the given id.
    // Return the matching vehicle, or null if no vehicle has that id.
    Vehicle getVehicle(int id);

    // Remove a vehicle from the inventory.
    // Return true if the vehicle was in the inventory and removed.
    boolean removeVehicle(Vehicle vehicle);
}
