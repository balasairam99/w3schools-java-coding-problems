import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter score : ");
        int score = Integer.parseInt(sc.nextLine().trim());

        // Print the grade
      char ch;
      	if(score >= 90){
         ch = 'A';
        }else if(score >= 80){
          ch = 'B';
          }else if(score >= 70){
          	ch = 'C';
        }else if(score >= 60){
          ch = 'D';
        }else{
          ch = 'F';
          }
      System.out.print(ch);
      sc.close();
    }
}
