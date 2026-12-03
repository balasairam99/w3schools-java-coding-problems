import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to check the range : ");
        int num = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter low range value : ");
        int low = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter high range value : ");
        int high = Integer.parseInt(sc.nextLine().trim());

        // Check and print
      	if((num >= low) && (num <= high)){
          System.out.print("In range");
        }else{
          System.out.print("Out of range");
        }
      
      
        sc.close();
     
    }
}
