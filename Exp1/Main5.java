//adding two numbers
import java.util.Scanner;
public class Main5 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("enter number: ");
    int a =scanner.nextInt();
    System.out.println("enter numbr:");
    int b=scanner.nextInt();
    System.out.println("addition of these two numbers: " + (a+b));
    scanner.close();
    }
    
}
