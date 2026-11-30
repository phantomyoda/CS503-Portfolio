import java.util.List;

// The view in the Model-View-Controller design: everything the user
// sees and everything the user types goes through this class.
// The view owns its user-interface object (composition): the
// interface is supplied through the constructor and the view uses it
// for all prompts and output.
public class VehicleInventoryView {

    // Console interface used for all prompts and output.
    private VehicleInventoryUI ui;

    // The vehicle type most recently validated by enterVehicleType.
    // The UML specifies enterVehicleType as returning void, so the
    // validated type has to be kept here and read back through
    // getVehicleType, so the controller can pass it to
    // enterNewVehicleData. The stored type is always lowercase.
    private String vehicleType;

    // Create the view with the console interface it will use.
    public VehicleInventoryView(VehicleInventoryUI ui) {
        this.ui = ui;
    }

    // Return the vehicle type validated by the last enterVehicleType
    // call ("boat", "car", or "plane", in lowercase).
    public String getVehicleType() {
        return vehicleType;
    }

    // Display one menu action per line, matching the sample screens.
    public void displayMainMenu() {
        ui.output("\nMain Menu\n"
                + "1: Display All Vehicles.\n"
                + "2: Add Vehicle.\n"
                + "3: View Vehicle.\n"
                + "4: Remove Vehicle.\n"
                + "5: Exit.\n");
    }

    // Display a message on its own line.
    public void displayMessage(String message) {
        ui.output(message + "\n");
    }

    // Display every vehicle in the given list under a column header.
    // With an empty list, only the menu line and the header appear.
    public void displayAllVehicles(List<Vehicle> vehicles) {
        displayMessage("Display Vehicles Menu:");
        ui.output(String.format("%-8s %-25s %14s %10s%n",
                "ID", "Name", "Price", "In Stock"));
        for (Vehicle vehicle : vehicles) {
            ui.output(String.format(java.util.Locale.US,
                    "%-8d %-25s %14.2f %10s%n", vehicle.getId(),
                    vehicle.getName(), vehicle.getPrice(),
                    vehicle.isInStock()));
        }
    }

    // Display one vehicle's details, including the field that only
    // applies to its type (hull size for a boat, all-wheel drive for
    // a car, twin engine for a plane).
    public void displayVehicleInfo(Vehicle vehicle) {
        displayMessage("ID: " + vehicle.getId());
        displayMessage("Name: " + vehicle.getName());
        displayMessage(String.format(java.util.Locale.US,
                "Price: %.2f", vehicle.getPrice()));
        displayMessage("In Stock: " + vehicle.isInStock());
        // Show the type-specific field. The instanceof checks pick
        // the subclass so the right field is shown for each type.
        if (vehicle instanceof Boat) {
            displayMessage("Hull Size: "
                    + ((Boat) vehicle).getHullSize());
        } else if (vehicle instanceof Car) {
            displayMessage("All Wheel Drive: "
                    + ((Car) vehicle).isAwd());
        } else if (vehicle instanceof Plane) {
            displayMessage("Twin Engine: "
                    + ((Plane) vehicle).isTwinEngine());
        }
    }

    // Display a prompt and read the user's integer entry.
    public int enterMenuChoice(String prompt) {
        return ui.inputInt(prompt);
    }

    // Read an id separately from menu choices, as the graphical UML
    // specifies. Invalid integers propagate to the controller, which
    // displays one failure message and shuts down for view/remove.
    public int enterVehicleId(String prompt) {
        return ui.inputInt(prompt);
    }

    // Prompt for the data of a new vehicle of the given type and
    // build the matching subclass object.
    // The numeric and boolean prompts throw an InputMismatchException
    // on bad input, which is deliberately allowed to propagate to the
    // controller so the add flow can shut the program down with a
    // single error message.
    public Vehicle enterNewVehicleData(String vehicleType) {
        int id = ui.inputInt("Enter id: ");
        String name = ui.inputString("Enter name: ");
        double price = ui.inputDouble("Enter price: ");
        boolean inStock = ui.inputBoolean(
                "In stock? (Enter true or false): ");

        if (vehicleType.equalsIgnoreCase("car")) {
            boolean awd = ui.inputBoolean(
                    "All Wheel Drive? (Enter true or false): ");
            return new Car(id, name, price, inStock, awd);
        } else if (vehicleType.equalsIgnoreCase("boat")) {
            double hullSize = ui.inputDouble("Enter hull size: ");
            return new Boat(id, name, price, inStock, hullSize);
        } else {
            boolean twinEngine = ui.inputBoolean(
                    "Twin Engine? (Enter true or false): ");
            return new Plane(id, name, price, inStock, twinEngine);
        }
    }

    // Prompt until a valid vehicle type is entered, then return it.
// Ignore capitalization and surrounding spaces.
public String enterVehicleType(String prompt) {
    while (true) {
        String enteredType = ui.inputString(prompt).trim();

        if (enteredType.equalsIgnoreCase("boat")
                || enteredType.equalsIgnoreCase("car")
                || enteredType.equalsIgnoreCase("plane")) {
            return enteredType.toLowerCase(java.util.Locale.ROOT);
        }

        displayMessage("Invalid choice!");
        }
    }
}
