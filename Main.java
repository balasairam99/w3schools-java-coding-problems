import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence : ");
        String sentence = sc.nextLine().trim();

        // Reverse the words and print
        String[] words = sentence.split(" ");
   			for(int i = words.length - 1; i >= 0; i--){
          System.out.print(words[i]);
          if(i > 0){
            System.out.print(" ");
          }
        }
        sc.close();
      
    }
}
