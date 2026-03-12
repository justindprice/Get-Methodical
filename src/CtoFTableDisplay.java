import java.util.Scanner;

public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.printf("%-10s | %-10s\n", "Celsius", "Fahrenheit");
        System.out.println("---------------------------");

        // Loop from -100 to 100 in 1-degree increments [cite: 183]
        for (int c = -100; c <= 100; c++) {
            double f = CtoF((double) c);
            System.out.printf("%-10d | %-10.2f\n", c, f);
        }
    }

    /**
     * Converts Celsius to Fahrenheit [cite: 178, 179]
     * @param Celsius the temperature in Celsius
     * @return the equivalent temperature in Fahrenheit
     */
    public static double CtoF(double Celsius) {
        return (Celsius * 9 / 5) + 32;
    }
}