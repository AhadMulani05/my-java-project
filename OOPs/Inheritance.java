class Person {
    String name;
    int age;
}

class Stud extends Person {
    int stdId;

    Stud(String name, int age, int stdId) {
        this.name = name;
        this.age = age;
        this.stdId = stdId;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(stdId);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Stud s1 = new Stud("Ahad", 21, 101);

        s1.display();
    }
}
