//multiplication table
import java.util.Scanner;
public class Main8 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a num:");
        int num = scanner.nextInt();
        for (int i=1;i<=10;i++)
            System.out.println(num*i);
        scanner.close();
        
    }
    
}
