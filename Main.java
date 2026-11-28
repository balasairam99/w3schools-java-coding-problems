import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.print("Enter name :");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();

        // Print the greeting lines
      	System.out.println("Hello, " + name +"!");
      	System.out.println("Welcome to programming!");
        sc.close();
    }
}
