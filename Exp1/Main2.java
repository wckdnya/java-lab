//2. check palindrome
import java.util.Scanner;
public class Main2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter value for n");
        int n = scanner.nextInt();
        int x=n;
        int rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n=n/10;
        }
        if(x==rev)
            System.out.println("palindrom");
        else
            System.out.println("not a palindrome");
        scanner.close();
    }
    
}
