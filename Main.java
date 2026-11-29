import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temprature in 'celsius' :");
        int celsius = Integer.parseInt(sc.nextLine().trim());

        // Calculate fahrenheit
				float fahrenheit = celsius * 9/5 + 32;
        // Print the results
        System.out.println(celsius + " Celsius = "+ fahrenheit + " Fahrenheit");
    }
}
