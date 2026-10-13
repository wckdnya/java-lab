//recursive sum of digits in an arrya
public class Main10 {
    static int sum(int n){
        if (n ==0)
            return 0;
        return n%10+sum(n/10);

    }
    public static void main(String[] args){
        int[] a ={12,37,48};
        int total = sum(a[0]) + sum(a[1])+ sum(a[2]);
        System.out.println(total);
    }
}
