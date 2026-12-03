import java.util.Scanner;
//Shout It Out
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word : ");
        String word = sc.nextLine().trim();

        // Print first and last character
      	System.out.println("First: " + word.charAt(0));
      	System.out.print("Last: " + word.charAt(word.length()-1));
      
      
        sc.close();
     
    }
}
