import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double totalCost = 0;
        boolean hasMore = true;

        do {
            double itemPrice = SafeInput.getRangedDouble(in, "Enter item price", 0.50, 10.00);
            totalCost += itemPrice;
            hasMore = SafeInput.getYNConfirm(in, "Do you have more items?");
        } while (hasMore);

        System.out.printf("\nTotal cost: $%.2f\n", totalCost);
    }
}