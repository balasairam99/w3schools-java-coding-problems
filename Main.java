import java.util.Scanner;
public class Main {
    static long factorial(int n) {
        // Return the factorial of n
      	int fact = 1;
        
                  for(int i = 1; i <= n; i++){
                    fact = fact*i;
                  }
            	    return fact;
           
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = Integer.parseInt(sc.nextLine().trim());
        System.out.println(num + "! = " + factorial(num));
       sc.close();
    }

}