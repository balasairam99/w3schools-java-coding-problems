import java.util.Scanner;
//Simple Calculator
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter b value : ");
        int b = Integer.parseInt(sc.nextLine().trim());

        // Print the four operations
      	System.out.printf(a +" + " + b + " = %d%n" ,a+b);
      	System.out.printf(a +" - " + b + " = %d%n" ,a-b);
      	System.out.println(a +" * " + b + " = " +a*b);
      	System.out.println(a +" / " + b + " = " +a/b);
        sc.close();
    }
}
