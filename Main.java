import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       //Sentence into Title Case
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter a sentence : ");
       String sentence = sc.nextLine().trim();
       StringBuilder sb = new StringBuilder();
      String[] words = sentence.split(" ");
       for(int i = 0; i < words.length; i++){
        String word = words[i];
        sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));

        if(i < words.length - 1){
          sb.append(" ");
        }
       }
      System.out.print(sb);
      sc.close();
    }
}
