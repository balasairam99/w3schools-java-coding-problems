import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter collatz number : ");
        long n = Long.parseLong(sc.nextLine().trim());

        // Count steps to reach 1
      int count = 0;
      if(n > 0){
  
        while(n!=1){
          count+=1;
          if(n % 2 == 0){
            n = n/2;
            
          }else{
            n = (n * 3) + 1;
          }
        } 
      }
      System.out.print("Steps: " + count);
      sc.close();
     }
}
