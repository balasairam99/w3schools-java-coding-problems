import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Width : ");
        int width = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter Height : ");
        int height = Integer.parseInt(sc.nextLine().trim());

        // Print the rectangle border
      	for(int i = 1; i <= height; i++){
          for(int j = 1; j <= width; j++){
            	if((i == 1 || i == height) || (j==1 && (i!=1 || i!=height)) || (j==width && (i!=1 || i!=height) )){
                System.out.print("*");
              }else{
                System.out.print(" ");
              }
          }
          System.out.println();
        }
        sc.close();
    }
}
