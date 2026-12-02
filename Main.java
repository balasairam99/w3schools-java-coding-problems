import java.util.Scanner;
//Split Bill
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total amount : ");
        double total = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Enter number of persons to split the bill : ");
        int people = Integer.parseInt(sc.nextLine().trim());

        // Calculate and print
      double bill = total/people;
      System.out.printf("Each pays: %.2f", bill);
      sc.close();
    }
}
