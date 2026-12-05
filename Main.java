import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number of values to print : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Read scores and calculate average
        double sum = 0;
		  for(int i = 1; i <= n; i++){
          System.out.print("Enter value : "); 
          double score = Integer.parseInt(sc.nextLine().trim());
          sum+=score;
        }
      	double result = sum/n;
        // Print the average
        System.out.format("Average: %.1f",result);
        sc.close();
    }
}
