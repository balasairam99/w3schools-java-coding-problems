import java.util.Scanner;
//Discount Price
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter price : ");
        
        double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Enter discout percentage : ");
        int discountPercent = Integer.parseInt(sc.nextLine().trim());

        // Calculate discount and final price
		double discount = price * discountPercent/100;
      	double finalPrice = price - discount;
        // Print results
      System.out.printf("Discount: %.2f%n" , discount);
      System.out.printf("Final price: %.2f" , finalPrice);
        sc.close();
    }
}
