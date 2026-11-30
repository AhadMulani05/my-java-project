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

class Empolyee {
    String name;
    int sal;

    Empolyee(String name, int sal) {
        this.name = name;
        this.sal = sal;
    }

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Sal: " + sal);
    }
}

class Developer extends Empolyee {
    String programmingLanguage;

    Developer(String name, int sal, String programmingLanguage) {
        super(name, sal);
        this.programmingLanguage = programmingLanguage;
    }

    void writeCode() {
        System.out.println("Programming lang: " + programmingLanguage);
        System.out.println("Developer is writing code");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Developer d1 = new Developer("Ahad", 50000, "Java");

        d1.displayEmployee();
        d1.writeCode();
    }
}
