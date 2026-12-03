import java.util.Scanner;
//Shout It Out
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word : ");
         String word = sc.nextLine().trim();

        // Print uppercase and length
        System.out.println(word.toUpperCase());
        System.out.print("Length: " + word.length());
      
      
        sc.close();
     
    }
}
