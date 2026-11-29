import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name : ");
        String firstName = sc.nextLine().trim();
        System.out.print("Enter last name : ");
        String lastName = sc.nextLine().trim();

        // Create username (lowercase, no space)
				String username = firstName + lastName;
      	String lowercase = username.toLowerCase();
        // Create initials (uppercase first letters)
      	String initials = (Character.toString(firstName.charAt(0)) + Character.toString(lastName.charAt(0))).toUpperCase();  

        // Print results
      System.out.println("Username: " + lowercase);
      System.out.print("Initials: " + initials);
    sc.close();
    }
}
