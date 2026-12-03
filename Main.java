import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter age : ");
      int age = Integer.parseInt(sc.nextLine().trim());

        // Determine ticket type and price
      	String str;
      	int price;
				if(age < 12) {
          str = "Child";
          price = 5;
        }else if(age >= 12 && age < 65){
          str = "Adult";
          price = 15;
        }else{
					 str = "Senior";
          price = 8;
        }
        // Print results
      System.out.println(str);
      System.out.print("$" + price);
      
      
        sc.close();
     
    }
}
