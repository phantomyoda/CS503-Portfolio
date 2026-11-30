// Console user-interface contract for the inventory application.
// The view talks to this interface instead of to System.in and
// System.out directly, so the way input and output happen can change
// without touching the view or the controller.
public interface VehicleInventoryUI {

    // Display a message to the user.
    void output(String message);

    // Display a prompt and read an integer from the user.
    int inputInt(String prompt);

    // Display a prompt and read a line of text from the user.
    String inputString(String prompt);

    // Display a prompt and read a decimal number from the user.
    double inputDouble(String prompt);

    // Display a prompt and read a boolean value from the user.
    boolean inputBoolean(String prompt);
}
