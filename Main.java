import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         String text = sc.nextLine().trim().toLowerCase();

        // Count vowels and print
        String vowels = "aeiou";
        int count = 0;
        for(int i = 0; i < text.length(); i++){
          if(vowels.indexOf(text.charAt(i)) != -1){
            count+=1;
          }
        }
        System.out.print("Vowels: " + count);
   

      sc.close();
    }
}
