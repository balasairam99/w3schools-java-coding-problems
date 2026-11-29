import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name : ");
        String name = sc.nextLine();
        System.out.print("Enter age : ");
        int age = Integer.parseInt(sc.nextLine().trim());

        // Check and print
      	if(age >= 18){
          System.out.print(name + " can vote");
        }else{
          System.out.print(name + " cannot vote");
        }
        sc.close();
    }
}
