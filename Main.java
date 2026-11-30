import java.util.Scanner;
import java.lang.Math;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the shape name : ");
        String shape = sc.nextLine().trim();

        // Read measurements and calculate area
        double area = 0;
		if(shape.equals("rectangle")){
          System.out.print("Enter width of rectangle : ");
          float width = sc.nextInt();
          System.out.print("Enter height of rectangle : ");
          float height = sc.nextInt();
           area  = width * height;
        } 
        else if(shape.equals("triangle")){
            System.out.print("Eneter base of the triangle : ");
          	float base = sc.nextInt();
            System.out.print("Enter height of triangle : ");
          	float height = sc.nextInt();
            area = base * height / 2;
        }
        else if(shape.equals("circle")){
            System.out.print("Enter the radius of the circle : ");
          float radius = sc.nextInt();
          area = Math.PI * radius * radius;
        }
        // Print the area
      System.out.format("Area: %.2f" ,area);
      sc.close();
    }
}
