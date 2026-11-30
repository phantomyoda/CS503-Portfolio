import java.util.ArrayList;
import java.util.List;

// In-memory implementation of the vehicle data-access interface.
// Vehicles are kept in an ArrayList. The list is static, so every
// DAO instance in the program shares the same inventory data.
public class VehicleInventoryDaoImpl implements VehicleInventoryDao {

    // The shared inventory list, backed by an ArrayList.
    private static List<Vehicle> vehicles = new ArrayList<>();

    // Return every vehicle currently in the inventory.
    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

    // Add the vehicle only when its ID is not already stored.
    @Override
    public void addVehicle(Vehicle vehicle) {
        if (getVehicle(vehicle.getId()) == null) {
            vehicles.add(vehicle);
        }
    }

    // Find the vehicle with the given id by scanning the list.
    // Returning null when no vehicle matches lets the caller tell
    // "not found" apart from a real vehicle, so view and remove flows
    // can report "Vehicle not found!" instead of failing.
    @Override
    public Vehicle getVehicle(int id) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId() == id) {
                return vehicle;
            }
        }
        return null;
    }

    // Remove the stored vehicle matching the supplied vehicle's ID.
    @Override
    public boolean removeVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }

        Vehicle storedVehicle = getVehicle(vehicle.getId());
        return storedVehicle != null && vehicles.remove(storedVehicle);
    }
}
