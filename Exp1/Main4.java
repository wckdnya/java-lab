//check whether a number is +ve -ve or 0
import java.util.Scanner;
public class Main4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a number");
        int n = scanner.nextInt();
        if (n>0)
            System.out.println("positiive");
        else if (n<0)
            System.out.println("negative");
        else
            System.out.println("zero");
        scanner.close();
    }
}