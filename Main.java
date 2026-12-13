

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Check if prime and print
      boolean isPrime = true;
      for(int i = 2; i * i <= n; i++){
        if(n % i == 0){
          isPrime = false;
          break;
        }
      }
      if(isPrime){
        System.out.print("Prime");
      }else{
        System.out.print("Not prime");
      }
      
      sc.close();
    }
}
