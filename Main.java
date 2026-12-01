import java.util.Scanner;
//Exchange rate
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount you want to exchange : ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Enter rate of exchange : ");
        double rate = Double.parseDouble(sc.nextLine().trim());

        // Calculate and print result
        System.out.printf("Result: %.2f", amount*rate);
        sc.close();
    }
}
