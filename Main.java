import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a floating point number : ");
        double n = Double.parseDouble(sc.nextLine().trim());

        // Print rounded
        System.out.print("Rounded: " + Math.round(n));
      
        sc.close();

    }
}
