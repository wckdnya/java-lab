//1. single inheritance
class Animal1 {
    String name;

    Animal1(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }
}

class Dog1 extends Animal1 {
    Dog1(String name) {
        super(name);
    }

    void bark() {
        System.out.println(name + " is barking.");
    }
}

public class Main1 {
    public static void main(String[] args) {
        Dog1 d = new Dog1("Tommy");
        d.eat();
        d.bark();
    }
}