//suma nd avergae of array elements 
public class Main9 {
    public static void main(String[] args){
        int[]a={23,24,25,26,27,28,29};
        int sum =0;
        for(int i=0;i<a.length;i++)
            sum += a[i];
        System.out.println("ssum= "+sum);
        System.out.println("average= "+ (double)sum/a.length);

    }
    
}
