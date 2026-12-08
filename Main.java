import java.util.Scanner;
//Palindrome or Not
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter word : ");
        String word = sc.nextLine().trim().toLowerCase();
        String rev = new StringBuilder(word).reverse().toString();

      
      	if(word.equals(rev)){
          System.out.print("Yes");
        }else{
          System.out.print("No");
        }
     sc.close();
    }
}
