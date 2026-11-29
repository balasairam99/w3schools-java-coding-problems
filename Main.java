import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Check if even or odd and print
      if (n % 2 == 0) {
					System.out.println("Even");
      } else {
        	System.out.println("Odd");
      }
    }
}
