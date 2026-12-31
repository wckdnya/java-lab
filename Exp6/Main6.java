//6. write a java program to calculate the standard deviation of student marks.
//123
class Student6 {
    int[] marks = {85, 90, 78, 92, 88};

    void standardDeviation() {
        int sum = 0;
        for (int m : marks) {
            sum = sum + m;
        }
        double mean = (double) sum / marks.length;

        double sumSquares = 0;
        for (int m : marks) {
            sumSquares = sumSquares + Math.pow(m - mean, 2);
        }
        double variance = sumSquares / marks.length;
        double sd = Math.sqrt(variance);

        System.out.println("Mean Marks: " + mean);
        System.out.println("Standard Deviation: " + sd);
    }
}

public class Main6 {
    public static void main(String[] args) {
        Student6 s1 = new Student6();
        s1.standardDeviation();
    }
}