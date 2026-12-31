//3. write a java program to calculate the average of student marks.
//123
class Student3 {
    int[] marks = {85, 90, 78, 92, 88};

    void average() {
        int sum = 0;
        for (int m : marks) {
            sum = sum + m;
        }
        double avg = (double) sum / marks.length;
        System.out.println("Average Marks: " + avg);
    }
}

public class Main3 {
    public static void main(String[] args) {
        Student3 s1 = new Student3();
        s1.average();
    }
}