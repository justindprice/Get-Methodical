import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Prompt for favorite integer [cite: 134]
        int favInt = SafeInput.getInt(in, "Enter your favorite integer");

        // Prompt for favorite double [cite: 134]
        double favDouble = SafeInput.getDouble(in, "Enter your favorite double");

        System.out.println("\nYour favorite integer is: " + favInt);
        System.out.println("Your favorite double is: " + favDouble);
    }
}