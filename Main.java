import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a message : ");
        String message = sc.nextLine().trim();
        System.out.print("Enter number of times you want to print the message : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Print the message n times
        for(int i = 1; i <= n; i++){
          System.out.println(message);
        }
        sc.close();
    }
}
