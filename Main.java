import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Check and print
      	String num ;
      	if(n < 0){
          num = "Negative";
        }else if(n == 0){
          num = "Zero";
        }else{
          num = "Positive";
        }
       System.out.print(num);
      
        sc.close();
     
    }
}
