import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total seconds : ");
        int total = Integer.parseInt(sc.nextLine().trim());

        // Calculate hours, minutes, seconds
      	int hours = total/(60*60);
      	int remainingSeconds = total % 3600;
      	int minutes = remainingSeconds / 60;
      	int seconds = remainingSeconds % 60;

        // Print the result
      System.out.print(hours + "h " + minutes + "m " + seconds + "s");
      sc.close();
    }
}
