class Person {
    void displayInfo() {
        System.out.println("This is a person.");
    }
}

class Doctor extends Person {
    void work() {
        System.out.println("Doctor treats patients.");
    }
}

class Teacher extends Person {
    void work() {
        System.out.println("Teacher teaches students.");
    }
}

class Engineer extends Person {
    void work() {
        System.out.println("Engineer builds systems and structures.");
    }
}

public class task2 {
    public static void main(String[] args) {
        Doctor d = new Doctor();
        Teacher t = new Teacher();
        Engineer e = new Engineer();

        d.displayInfo();
        d.work();

        System.out.println();

        t.displayInfo();
        t.work();

        System.out.println();

        e.displayInfo();
        e.work();
    }
}