import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter item name : ");
        String item = sc.nextLine().trim();
        System.out.print("Enter price of item : ");
        double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Enter quantity : ");
        int quantity = Integer.parseInt(sc.nextLine().trim());

        // Calculate total and print receipt
      	double total = price * quantity;
      	System.out.println("Item: " + item);
      	System.out.format("Price: $%.2f%n",price);
        System.out.println("Quantity: " + quantity); 
      	System.out.format("Total: $%.2f",total); 
        sc.close();
    }
}
