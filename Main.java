import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Year : ");
        int year = Integer.parseInt(sc.nextLine().trim());
        String str;
        if(year % 4 == 0){
            if(year % 100 != 0){
                str = "Leap year";
            }else{
                if(year % 400 == 0){
                    str = "Leap year";
                }else{
                    str = "Not a leap year";
                }
            }
        }else{
            str = "Not a leap year";
        }
      
      System.out.print("Year is : "+ str);
        sc.close();

    }
}
