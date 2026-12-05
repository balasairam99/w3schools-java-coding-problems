import java.util.Scanner;

public class Main {
    public static void calculateTip(double bill, int tipPercent) {
        // Calculate tip and total
      double tip = bill * tipPercent/100;
      double totalBill = bill + tip;
        // Print formatted results
      System.out.printf("Bill: $%.2f%n",bill);
      System.out.printf("Tip: $%.2f%n",tip);
      System.out.printf("Total: $%.2f", totalBill);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bill amount : ");
        double bill = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Enter tip percentage : "); 
        int tipPercent = Integer.parseInt(sc.nextLine().trim());

        calculateTip(bill, tipPercent);
        sc.close();
    }
}
