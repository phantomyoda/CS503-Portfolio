// Entry point for the General Vehicle Rentals inventory application.
// Build the pieces of the Model-View-Controller design and connect them
// together: the console interface goes into the view, and the view and
// data-access object go into the controller. The controller then runs
// the program.
public class VehicleInventoryApp {

    // Start the inventory application.
    public static void main(String[] args) {
        VehicleInventoryUI ui = new VehicleInventoryUIImpl();
        VehicleInventoryView view = new VehicleInventoryView(ui);
        VehicleInventoryDao dao = new VehicleInventoryDaoImpl();
        VehicleInventoryController controller =
                new VehicleInventoryController(view, dao);
        controller.start();
    }
}
