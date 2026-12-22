import java.util.Scanner;
public class Main {
    static int[] doubleAll(int[] numbers) {
        int[] result = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++){
           result[i] = numbers[i] * 2;
        }
        // Return a new array with each number doubled
        return result;
    }
  	public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter number of numbers: ");
      int count = Integer.parseInt(sc.nextLine());
      int[] arr = new int[count];
      for(int i = 0; i < count; i++){
        System.out.print("Enter a number : ");
        arr[i] = sc.nextInt();
      }
       int[] output  = doubleAll(arr);
       for (int i = 0; i < output.length; i++) {
         if (i > 0) {
           System.out.print(" ");
         }
         System.out.print(output[i]);
       }
       System.out.println();
     
       
       sc.close();
    }
        
}
