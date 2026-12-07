import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
         int day = Integer.parseInt(sc.nextLine().trim());

        // Print the day name
      String str;
      switch(day){
          case 1:{
            str = "Monday";
            break;
          }case 2:{
            str = "Tuesday";
            break;
          } case 3: {
            str = "Wednesday";
            break;
          }case 4:{
            str = "Thursday";
            break;
          } case 5: {
            str = "Friday";
            break;
          } case 6: {
            str = "Saturday";
            break;
          } case 7:{
            str = "Sunday";
            break;
          }default: {
            str = "Invalid";
          }
      } 
      System.out.print(str);

        sc.close();
    }
}
