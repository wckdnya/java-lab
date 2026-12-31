//3. method overriding
class Shape {
    void area() {
        System.out.println("Area formula depends on the shape.");
    }
}

class Circle extends Shape {
    double radius = 5.0;
    void area() {
        double result = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

class Rectangle extends Shape {
    double length = 4.0, width = 6.0;
    void area() {
        double result = length * width;
        System.out.println("Area of Rectangle: " + result);
    }
}

public class MethodOverridingDemo {
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();
        c.area();
        r.area();
    }
}
