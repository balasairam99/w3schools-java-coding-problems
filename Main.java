import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first value : ");
        String a = sc.nextLine().trim();
        System.out.print("Enter second value : ");
        String b = sc.nextLine().trim();

        // Print them swapped
      	String temp;
      	temp = a;
      	a = b;
      	b = temp;
      	System.out.println(a);
      	System.out.println(b);
        sc.close();
    }
}
