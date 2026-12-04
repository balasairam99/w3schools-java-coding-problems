import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Calculate and print the sum
      	int num = n*(n+1)/2;
        System.out.print("Sum: " + num);
      
      
      sc.close();
    }
}
