import java.util.Scanner;
public class Main {
    

    public static void main(String[] args) {
        //Sum of numbers
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many numbers you want to enter : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Read numbers and calculate sum
			int sum = 0;	
        for(int i = 1; i <= n; i++){
            System.out.println("Enter number : ");
         sum = sum + sc.nextInt();
        }
        // Print the sum
        System.out.print("Sum: " + sum);
        sc.close();
    }

}