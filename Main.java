import java.util.Scanner;
import java.lang.Math;
//Circle Properties
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of circle : ");
        double radius = Double.parseDouble(sc.nextLine().trim());

        // Calculate and print
      	double area = Math.PI * radius * radius;
      	double circumference = 2 * Math.PI * radius;
      
      System.out.printf("Area: %.2f%n", area);
      System.out.printf("Circumference: %.2f", circumference);
      sc.close();
    }
}
