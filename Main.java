import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side 1 : ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter side 2 : ");
        int b = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter side 3 : ");
        int c = Integer.parseInt(sc.nextLine().trim());

        // Classify and print
      	if((a+b > c) && (b+c > a) && (c+a >b)){
    	    if((a==b) && (b==c) && (c==a)){
            System.out.print("Equilateral");
          }
          else if((a==b )|| (b==c) ||(c==a)){
            System.out.print("Isosceles");
          }
          else if((a!=b) && (b!=c) && (c!=a)){
            System.out.print("Scalene");
          }
        }else{
          System.out.print("Not a triangle");
        }
        sc.close();
    }
}
