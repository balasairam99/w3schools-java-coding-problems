import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter name : ");
        String name = sc.nextLine().trim();
        System.out.print("Enter age : ");
        String age = sc.nextLine().trim();
        System.out.print("Enter city : ");
        String city = sc.nextLine().trim();

        // Print the info
      System.out.println("Name: " + name);
      System.out.println("Age: " + age);
      System.out.print("City: " + city);
      sc.close();
    }
}
