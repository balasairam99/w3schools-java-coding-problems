import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++){
            System.out.print("Enter a value : ");
            numbers[i] = Integer.parseInt(sc.nextLine().trim());
        } 
        System.out.print("Enter the target number : ");
        int target = Integer.parseInt(sc.nextLine().trim());

        // Count and print
      	int sum = 0;
      	for(int i = 0; i < n; i++){
          if(numbers[i] == target){
            sum+=1;
          }
        }
      	System.out.print("Count: " + sum);
      sc.close();
    }
}
