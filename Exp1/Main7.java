//calculate factorial 
import java.util.Scanner;
public class Main7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a number");
        int num = scanner.nextInt();
        int fact =0;
        for (int i=1;i<=num;i++)
            fact=fact*i;
        System.out.println(fact);
        scanner.close();
    }
}
