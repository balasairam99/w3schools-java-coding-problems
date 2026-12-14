import java.util.Scanner;

public class Main {
    static int minOfThree(int a, int b, int c) {
        // Return the smallest of the three numbers
      	int min = a;
      	if(b < min){
          min = b;
        }
      	if(c < min){
          min = c;
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter number : ");
        int b = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter number : ");
        int c = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Min: " + minOfThree(a, b, c));
        sc.close();
    }
}
