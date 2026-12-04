import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 'a' value : ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter 'b' value : ");
        int b = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter 'c' value : ");
        int c = Integer.parseInt(sc.nextLine().trim());

        // Find and print the smallest
      int small;
      if(a < b){
        if(a < c){
          small = a;
        }else{
          small = c;
        }
      }else{
        if(b < c){
          small = b;
        }else{
          small = c;
        }
      }
      System.out.print("Smallest: " + small);
      sc.close();
    }
}
