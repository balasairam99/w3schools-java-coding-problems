import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence : ");
        String sentence = sc.nextLine().trim();

        // Find and print the longest word
      	String[] words = sentence.split("\\s+");
      	String biggestWord = "";
      	for(String word : words){
          if(word.length() > biggestWord.length()){
            biggestWord = word;
          }
        }
      System.out.print(biggestWord);
      sc.close();
    }
}
