import java.util.Scanner;
//Word Counter
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence : ");
        String sentence = sc.nextLine().trim();

        String[] word = sentence.split("\\s+");
          System.out.println(word.length + " " + "words");
      
      
        sc.close();
     
    }
}
