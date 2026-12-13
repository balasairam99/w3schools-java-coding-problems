import java.util.Scanner;

public class Main {
    static boolean isPalindrome(String word) {

        // Return true if word is a palindrome
      String reverse = "";
      
      for(int i = word.length() - 1; i >= 0; i--){
        reverse+=word.charAt(i);
      }
      if(word.equals(reverse)){
        return true;
      }else{
        return false;
      }
      
      
    }
  public static void main(String[] args){
    
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a word : ");
    String word = sc.nextLine().toLowerCase();
    
    
    
    if(isPalindrome(word)){
      System.out.print("Yes");
    }else{
      System.out.print("No");
    }
    sc.close();
    
  }
}
