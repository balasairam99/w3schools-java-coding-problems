import java.util.Scanner;
//Digit Extractor
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter threee digit number : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Extract and print each digit
      	int ones  = n%10;
        n = n/10;
      	int tens = n%10;
      	n = n/10;
      	int hundreds = n%10;
      
      	System.out.println("Hundreds: " + hundreds);
      	System.out.println("Tens: " + tens);
      	System.out.print("Ones: " + ones);
        sc.close();
     
    }
}
