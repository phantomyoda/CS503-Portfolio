import java.util.InputMismatchException;
import java.util.Scanner;

// Scanner implementation of the console interface. Each prompt reads
// a whole line, so trailing text cannot be silently discarded.
public class VehicleInventoryUIImpl implements VehicleInventoryUI {

    // Keep one scanner so reads remain in order across all prompts.
    private Scanner keyboard;

    // Open the scanner on standard input.
    public VehicleInventoryUIImpl() {
        keyboard = new Scanner(System.in);
    }

    // Print exactly the supplied text, allowing prompts without a newline.
    @Override
    public void output(String message) {
        System.out.print(message);
    }

    // Read the complete line. NoSuchElementException on ended input is
    // handled by the controller rather than causing an endless retry.
    private String readLine(String prompt) {
        output(prompt);
        return keyboard.nextLine().trim();
    }

    // Require a complete integer within Java's int range. Text such as
    // "1 junk", decimal values, and integer overflow are rejected.
    // Convert parsing failures to the exception the controller expects:
    // retry menu choices, but shut down on invalid vehicle ids.
    @Override
    public int inputInt(String prompt) {
        String value = readLine(prompt);
        if (!value.matches("[+-]?[0-9]+")) {
            throw new InputMismatchException("Enter a whole number.");
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new InputMismatchException("Integer is out of range.");
        }
    }

    // Read a full line so vehicle names can contain spaces.
    @Override
    public String inputString(String prompt) {
        return readLine(prompt);
    }

    // Price and hull size must be finite, nonnegative decimal numbers.
    // Decimal/scientific notation is accepted, but trailing text, NaN,
    // infinity, negative values, and overflow are rejected. Invalid
    // values follow the specified single-message creation shutdown.
    @Override
    public double inputDouble(String prompt) {
        String value = readLine(prompt);
        if (!value.matches(
                "[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)"
                + "(?:[eE][+-]?[0-9]+)?")) {
            throw new InputMismatchException("Enter a decimal number.");
        }
        try {
            double number = Double.parseDouble(value);
            if (!Double.isFinite(number) || number < 0) {
                throw new InputMismatchException(
                        "Enter a finite, nonnegative number.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new InputMismatchException("Number is out of range.");
        }
    }

    // Accept only a complete true/false entry, ignoring letter case.
    // Boolean.parseBoolean alone would silently turn invalid text into
    // false, so validate first and let the controller handle failure.
    @Override
    public boolean inputBoolean(String prompt) {
        String value = readLine(prompt);
        if (!value.equalsIgnoreCase("true")
                && !value.equalsIgnoreCase("false")) {
            throw new InputMismatchException("Enter true or false.");
        }
        return Boolean.parseBoolean(value);
    }
}
