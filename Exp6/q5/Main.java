//5. write a java program to calculate the median of a set of marks.
//123
import java.util.Arrays;

class Student {
    int[] marks = {85, 90, 78, 92, 88};

    void median() {
        int[] sorted = marks.clone();
        Arrays.sort(sorted);
        int n = sorted.length;
        double med;
        if (n % 2 == 0) {
            med = (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
        } else {
            med = sorted[n / 2];
        }
        System.out.println("Median Marks: " + med);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.median();
    }
}
