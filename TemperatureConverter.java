import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * A console-based temperature conversion application.
 *
 * <p>This program allows a user to convert temperatures between Celsius,
 * Fahrenheit and Kelvin. It repeatedly presents a menu of conversion options,
 * accepts user input, performs the requested conversion and prints the result.
 * The loop continues until the user chooses to exit.</p>
 *
 * <p>The application demonstrates clean coding practices such as descriptive
 * names, elimination of duplication, input validation and polite error
 * handling.</p>
 */
public class TemperatureConverter {

    /** Offset used when converting Celsius to Kelvin. */
    private static final double KELVIN_OFFSET = 273.15;

    /** Scanner for reading console input. */
    private final Scanner scanner;

    /**
     * Creates a new {@code TemperatureConverter}.
     */
    public TemperatureConverter() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Converts a temperature from Celsius to Fahrenheit.
     *
     * @param celsius the temperature in degrees Celsius
     * @return the equivalent temperature in degrees Fahrenheit
     */
    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    /**
     * Converts a temperature from Fahrenheit to Celsius.
     *
     * @param fahrenheit the temperature in degrees Fahrenheit
     * @return the equivalent temperature in degrees Celsius
     */
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    /**
     * Converts a temperature from Celsius to Kelvin.
     *
     * @param celsius the temperature in degrees Celsius
     * @return the equivalent temperature in Kelvin
     */
    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }

    /**
     * Displays the conversion menu to the user.
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("Please choose an option:");
        System.out.println("1. Convert Celsius to Fahrenheit");
        System.out.println("2. Convert Fahrenheit to Celsius");
        System.out.println("3. Convert Celsius to Kelvin");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }

    /**
     * Reads a valid menu choice from the user.
     *
     * @return an integer between 1 and 4, inclusive
     */
    private int readMenuChoice() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
                System.out.print(
                        "Invalid choice. Please enter a number between 1 and 4: ");
            } catch (NumberFormatException e) {
                System.out.print(
                        "Invalid input. Please enter a number between 1 and 4: ");
            }
        }
    }

    /**
     * Reads a numeric temperature from the user.
     *
     * @param prompt the prompt to display before reading
     * @return the temperature entered by the user
     */
    private double readTemperature(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid temperature. Please enter a valid numeric value.");
            }
        }
    }

    /**
     * Runs the temperature conversion application.
     */
    public void run() {
        System.out.println("Welcome to the Temperature Converter!");
        boolean keepRunning = true;
        while (keepRunning) {
            displayMenu();
            int choice = readMenuChoice();
            switch (choice) {
                case 1:
                    double celsiusValue = readTemperature(
                            "Enter temperature in Celsius: ");
                    double fahrenheitResult = convertCelsiusToFahrenheit(celsiusValue);
                    System.out.printf(
                            "%.2f °C is %.2f °F%n",
                            celsiusValue, fahrenheitResult);
                    break;
                case 2:
                    double fahrenheitValue = readTemperature(
                            "Enter temperature in Fahrenheit: ");
                    double celsiusResult = convertFahrenheitToCelsius(fahrenheitValue);
                    System.out.printf(
                            "%.2f °F is %.2f °C%n",
                            fahrenheitValue, celsiusResult);
                    break;
                case 3:
                    double celsiusKelvinValue = readTemperature(
                            "Enter temperature in Celsius: ");
                    double kelvinResult = convertCelsiusToKelvin(celsiusKelvinValue);
                    System.out.printf(
                            "%.2f °C is %.2f K%n",
                            celsiusKelvinValue, kelvinResult);
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    keepRunning = false;
                    break;
                default:
                    // Should never reach here due to validation in readMenuChoice.
                    System.out.println(
                            "Unexpected error. Exiting program.");
                    keepRunning = false;
                    break;
            }
        }
        scanner.close();
    }

    /**
     * Main entry point for the application.
     *
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        TemperatureConverter converter = new TemperatureConverter();
        converter.run();
    }
}