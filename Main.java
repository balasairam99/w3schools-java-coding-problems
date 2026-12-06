import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter second number : ");
        int b = Integer.parseInt(sc.nextLine().trim());

        // Print the absolute difference
     // int abs = a-b;
      //	if(abs < 0 ){
        //  abs = abs*-1;
       // }
      System.out.print("Difference: " +  Math.abs(a-b)	);
      
        sc.close();

    }
}
