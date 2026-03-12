import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Test getNonZeroLenString
        System.out.println("Testing getNonZeroLenString...");
        SafeInput.getNonZeroLenString(in, "Please enter a non-empty string");

        // Test getInt
        System.out.println("\nTesting getInt...");
        SafeInput.getInt(in, "Please enter any integer");

        // Test getDouble
        System.out.println("\nTesting getDouble...");
        SafeInput.getDouble(in, "Please enter any double");

        // Test getRangedInt
        System.out.println("\nTesting getRangedInt...");
        SafeInput.getRangedInt(in, "Please enter an integer", 1, 10);

        // Test getRangedDouble
        System.out.println("\nTesting getRangedDouble...");
        SafeInput.getRangedDouble(in, "Please enter a double", 0.5, 9.5);

        // Test getYNConfirm
        System.out.println("\nTesting getYNConfirm...");
        SafeInput.getYNConfirm(in, "Do you want to continue?");

        // Test getRegExString
        System.out.println("\nTesting getRegExString (Social Security Number format)...");
        SafeInput.getRegExString(in, "Enter SSN", "^\\d{3}-\\d{2}-\\d{4}$");

        // Test prettyHeader
        System.out.println("\nTesting prettyHeader...");
        SafeInput.prettyHeader("Testing Complete");
    }
}