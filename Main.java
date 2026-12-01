import java.util.Scanner;
//Currency Exchange Rate
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weight in KG: ");
        double weight = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Enter height in meters: ");
        double height = Double.parseDouble(sc.nextLine().trim());

        // Calculate and print BMI
        double BMI = weight/ (height * height);
      
         System.out.printf("BMI: %.1f",BMI); 
         sc.close();
    }
}
