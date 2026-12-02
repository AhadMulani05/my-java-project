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

class GrandPa {
    void grand() {
        System.out.println("hi i am your grand pa");
    }
}

class Parent extends GrandPa {
    void show() {
        System.out.println("I am your dad...");
    }
}

class Child extends Parent {
    void display() {
        System.out.println("i am child brooooo");
    }
}

class Person1 {
    String name;

    Person1(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Name is: " + name);
    }
}

class Empl extends Person1 {
    int sal;

    Empl(String name, int sal) {
        super(name);
        this.sal = sal;
    }

    void displaySalary() {
        System.out.println("Salary: " + sal);
    }
}

class Develop extends Empl {
    String language;

    Develop(String name, int sal, String language) {
        super(name, sal);
        this.language = language;
    }

    void displayLanguage() {
        System.out.println("Language: " + language);
    }
}

class Tester extends Empl {
    String testingTool;

    Tester(String name, int sal, String testingTool) {
        super(name, sal);
        this.testingTool = testingTool;
    }

    void displayTestingTool() {
        System.out.println("Testing Tool: " + testingTool);
    }
}

abstract class Person2 {
    String name;
    int age;

    Person2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void showName() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    abstract void show();
}

interface Father {
    default void father() {
        System.out.println("Father");
    }
}

interface Mother {
    default void mother() {
        System.out.println("Mother");
    }
}

class Baby extends Person2 implements Father, Mother {

    Baby(String name, int age) {
        super(name, age);
    }

    @Override
    void show() {
        showName();
        Father.super.father();
        Mother.super.mother();
        System.out.println("I am child");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Baby b = new Baby("Ahad", 21);
        b.show();
    }
}
