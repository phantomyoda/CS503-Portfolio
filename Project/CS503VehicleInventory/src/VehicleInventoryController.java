import java.util.InputMismatchException;
import java.util.NoSuchElementException;

// The controller in the Model-View-Controller design: it runs the
// main menu loop and coordinates the view (what the user sees) with
// the data-access layer (where vehicles are stored).
// The controller owns its view and its data-access object
// (composition): both are supplied through the constructor.
public class VehicleInventoryController {

    // View used for all menus, prompts, and messages.
    private VehicleInventoryView view;

    // Data-access object used for all inventory storage.
    private VehicleInventoryDao dao;

    // Create the controller with the view and data-access object it
    // will coordinate.
    public VehicleInventoryController(VehicleInventoryView view,
            VehicleInventoryDao dao) {
        this.view = view;
        this.dao = dao;
    }

    // Run the main menu loop until the user exits or the program
    // shuts down after an input error.
    public void start() {
        while (true) {
            try {
                view.displayMainMenu();
                int choice = view.enterMenuChoice("Enter a choice: ");
                switch (choice) {
                    case 1:
                        listAllVehicles();
                        break;
                    case 2:
                        createVehicle();
                        break;
                    case 3:
                        findVehicle();
                        break;
                    case 4:
                        deleteVehicle();
                        break;
                    case 5:
                        shutDown("Good Bye!");
                        break;
                    default:
                        // Only choices 1-5 are valid. Any other
                        // number prints an error and the menu is
                        // shown again.
                        view.displayMessage("Invalid choice!");
                        break;
                }
            } catch (InputMismatchException e) {
                // A non-numeric menu choice throws an
                // InputMismatchException. The bad input was already
                // consumed by the UI layer, so the menu can simply
                // be shown again for another try.
                view.displayMessage("Invalid choice!");
            } catch (NoSuchElementException e) {
                // Ended input cannot be retried. Close once without a
                // stack trace; normal invalid values follow the rules above.
                shutDown("Input ended. System shutting down!");
            }
        }
    }

    // Display every vehicle currently in the inventory.
    public void listAllVehicles() {
        view.displayAllVehicles(dao.getAllVehicles());
    }

    // Run the add-vehicle flow: pick a type, enter the data, and
    // store the new vehicle unless its id is already in use.
    public void createVehicle() {
        view.displayMessage("Add Vehicle Menu:");
        try {
            // Retrieve the validated type and vehicle data through the view.
            String vehicleType = view.enterVehicleType(
                "Enter vehicle type (boat, car, or plane): ");
                Vehicle vehicle = view.enterNewVehicleData(vehicleType);
            // Ids must be unique. If the id is already in the
            // inventory, the new vehicle is rejected and the user
            // returns to the main menu.
            if (dao.getVehicle(vehicle.getId()) != null) {
                view.displayMessage(
                        "Vehicle ID already exists! Please try again!");
                return;
            }
            dao.addVehicle(vehicle);
        } catch (InputMismatchException e) {
            // A non-numeric id or price, or a value that is not
            // true or false for a boolean prompt, throws an
            // InputMismatchException. The spec requires one error
            // message and then a shutdown for these cases.
            shutDown("Vehicle Creation failed! System shutting down!");
        }
    }

    // Run the view-vehicle flow: ask for an id and show the matching
    // vehicle's details, or report that it was not found.
    public void findVehicle() {
        view.displayMessage("View Vehicle Menu:");
        try {
            int id = view.enterVehicleId("Enter Vehicle ID: ");
            Vehicle vehicle = dao.getVehicle(id);
            // A null result means no vehicle has this id, so report
            // it instead of showing details.
            if (vehicle == null) {
                view.displayMessage("Vehicle not found!");
            } else {
                view.displayMessage("Vehicle found!");
                view.displayVehicleInfo(vehicle);
            }
        } catch (InputMismatchException e) {
            // A non-numeric id throws an InputMismatchException.
            // The spec requires one error message and then a shutdown
            // for this case.
            shutDown("Vehicle Search failed! System shutting down!");
        }
    }

    // Run the remove-vehicle flow: ask for an id and remove the
    // matching vehicle, or report that it was not found.
    public void deleteVehicle() {
        view.displayMessage("Remove Vehicle Menu:");
        try {
            int id = view.enterVehicleId("Enter Vehicle ID: ");
            Vehicle vehicle = dao.getVehicle(id);
            // A null result means no vehicle has this id, so nothing
            // is removed and the user is told.
            if (vehicle == null) {
                view.displayMessage("Vehicle not found!");
            } else if (dao.removeVehicle(vehicle)) {
                view.displayMessage("Vehicle removed!");
            } else {
                view.displayMessage("Vehicle could not be removed!");
            }
        } catch (InputMismatchException e) {
            // A non-numeric id throws an InputMismatchException.
            // The spec requires one error message and then a shutdown
            // for this case.
            shutDown("Vehicle Deletion failed! System shutting down!");
        }
    }

    // Display a final message and end the program normally.
    public void shutDown(String message) {
        view.displayMessage(message);
        System.exit(0);
    }
}
