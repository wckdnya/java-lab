//2. multilevel inheritance
class Animal2 {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

class Dog2 extends Animal2 {
    void bark() {
        System.out.println("The dog barks.");
    }
}

class Puppy extends Dog2 {
    void weep() {
        System.out.println("The puppy weeps.");
    }
}

public class Main2 {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.weep();
    }
}