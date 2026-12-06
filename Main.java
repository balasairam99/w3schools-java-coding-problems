import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of values in an array :");
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
          System.out.print("Enter value : ");
           numbers[i] = Integer.parseInt(sc.nextLine().trim());
        }

        // Find and print min and max
        int min = numbers[0];
        int max = numbers[0];
        for(int i = 0; i < numbers.length; i++){
        if(numbers[i] < min){
          min = numbers[i];
        }
        if(numbers[i] > max){
          max = numbers[i];
        }
      }
      
        System.out.println("Min: " + min);
        System.out.print("Max: " + max);
        sc.close();

    }
}
