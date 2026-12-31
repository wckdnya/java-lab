//4. runtime polymorphism
class Employee {
    double calculateBonus() {
        return 0;
    }
}

class Manager extends Employee {
    double calculateBonus() {
        return 5000;
    }
}

class Developer extends Employee {
    double calculateBonus() {
        return 3000;
    }
}

public class RuntimePolymorphismDemo {
    public static void main(String[] args) {
        Employee e1 = new Manager();
        Employee e2 = new Developer();
        System.out.println("Manager bonus: " + e1.calculateBonus());
        System.out.println("Developer bonus: " + e2.calculateBonus());
    }
}
