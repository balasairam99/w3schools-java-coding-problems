import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter a word : ");
        String word = sc.nextLine().trim();
        System.out.print("Enter number of time word to be printed");
        int n = Integer.parseInt(sc.nextLine().trim());

        // Print the word repeated n times
      for(int i = 1; i <= n; i++){
        System.out.print(word);
      }
      
      
        sc.close();
     
    }
}
