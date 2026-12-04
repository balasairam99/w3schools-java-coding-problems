import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter number : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Count down from n to 1
				for(int i = n; i >= 1; i--){
          System.out.println(i);
        }
        // Print Go!
      System.out.print("Go!");
      sc.close();
    }
}
