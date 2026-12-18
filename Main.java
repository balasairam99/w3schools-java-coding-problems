import java.util.Scanner;

public class Main {
    static int recursiveSum(int n) {
        // Base case and recursive case
      if(n == 1){
        return n;
      }
      
        return recursiveSum(n-1) + n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Sum: " + recursiveSum(n));
        sc.close();
    }
}
