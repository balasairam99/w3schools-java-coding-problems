import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter role : ");
        String role = sc.nextLine().trim();
        System.out.print("Enter age : ");
        int age = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter membership : ");
        String membership = sc.nextLine().trim();

        // Check and print
      if(role.equals("admin") || (age >= 18 && membership.equals("yes"))){
        System.out.print("Access granted");
      }else{
        System.out.print("Access denied");
      }
      sc.close();
    }
}
