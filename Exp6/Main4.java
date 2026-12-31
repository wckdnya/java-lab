//4. write a java program to find the minimum and maximum marks.
//123
class Student4 {
    int[] marks = {85, 90, 78, 92, 88};

    void findMinMax() {
        int min = marks[0];
        int max = marks[0];
        for (int m : marks) {
            if (m < min) min = m;
            if (m > max) max = m;
        }
        System.out.println("Minimum Marks: " + min);
        System.out.println("Maximum Marks: " + max);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Student4 s1 = new Student4();
        s1.findMinMax();
    }
}