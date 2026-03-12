import java.util.Scanner;

public class SafeInput {

    /**
     * Part A: Get a string that is not empty
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    /**
     * Part B: Get an unconstrained integer
     */
    public static int getInt(Scanner pipe, String prompt) {
        int result = 0;
        boolean validInput = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                result = pipe.nextInt();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
            }
            pipe.nextLine(); // Clear buffer
        } while (!validInput);
        return result;
    }

    /**
     * Part C: Get an unconstrained double
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double result = 0;
        boolean validInput = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                result = pipe.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter a double.");
            }
            pipe.nextLine(); // Clear buffer
        } while (!validInput);
        return result;
    }

    /**
     * Part D: Get an integer within an inclusive range [cite: 92, 97]
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int result = 0;
        boolean validInput = false;
        do {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextInt()) {
                result = pipe.nextInt();
                if (result >= low && result <= high) {
                    validInput = true;
                } else {
                    System.out.println("Input out of range [" + low + "-" + high + "].");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
            }
            pipe.nextLine(); // Clear buffer
        } while (!validInput);
        return result;
    }

    /**
     * Part E: Get a double within an inclusive range [cite: 103, 106]
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double result = 0;
        boolean validInput = false;
        do {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextDouble()) {
                result = pipe.nextDouble();
                if (result >= low && result <= high) {
                    validInput = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("Invalid input.");
            }
            pipe.nextLine(); // Clear buffer
        } while (!validInput);
        return result;
    }

    /**
     * Part F: Get a Yes/No confirmation [cite: 111, 114]
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input = "";
        boolean result = false;
        boolean validInput = false;
        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine();
            if (input.equalsIgnoreCase("Y")) {
                result = true;
                validInput = true;
            } else if (input.equalsIgnoreCase("N")) {
                result = false;
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!validInput);
        return result;
    }

    /**
     * Part G: Get a string that matches a RegEx [cite: 119, 120]
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input = "";
        boolean validInput = false;
        do {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine();
            if (input.matches(regEx)) {
                validInput = true;
            } else {
                System.out.println("Input does not match pattern: " + regEx);
            }
        } while (!validInput);
        return input;
    }

    /**
     * Part H: Pretty Header [cite: 169]
     */
    public static void prettyHeader(String msg) {
        int totalWidth = 60;
        int msgWidth = msg.length();
        int padding = (totalWidth - 6 - msgWidth) / 2;

        // Top line
        for (int i = 0; i < totalWidth; i++) System.out.print("*");
        System.out.println();

        // Middle line
        System.out.print("***");
        for (int i = 0; i < padding; i++) System.out.print(" ");
        System.out.print(msg);
        for (int i = 0; i < (totalWidth - 6 - msgWidth - padding); i++) System.out.print(" ");
        System.out.println("***");

        // Bottom line
        for (int i = 0; i < totalWidth; i++) System.out.print("*");
        System.out.println();
    }
}