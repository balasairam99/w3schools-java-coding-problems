import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter word : ");
        String text = sc.nextLine();
        StringBuilder result = new StringBuilder();

        if(text.length() > 1){
            result.append(text.charAt(0));
            for(int i = 1; i < text.length(); i++){
                if(text.charAt(i) != text.charAt(i-1)){
                    result.append(text.charAt(i));
                }
            }
        }
        System.out.print(result);
        sc.close();
    }
}