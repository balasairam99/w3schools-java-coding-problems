import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter password : ");
      String password = sc.nextLine().trim();

        // Check length and print
      if(password.length() >= 8){
        System.out.print("Valid");
      }else {
        System.out.print("Invalid");
      }
      
      
        sc.close();
     
    }
}
