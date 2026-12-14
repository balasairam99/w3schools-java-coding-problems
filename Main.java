import java.util.Scanner;

public class Main {
    static int countDigits(int n) {
        // Return the number of digits in n
      	int count = 0;
      	while(n > 0){
          n = n/10;
          count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Digits: " + countDigits(n));
        sc.close();
    }
}
