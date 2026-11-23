class Car {
    String brand;
    String color;
    int speed;

    void start() {
        System.out.println(brand + "is starting");
    }

    void display() {
        System.out.println(brand);
        System.out.println(color);
        System.out.println(speed);
    }
}

class Students {
    String name;
    int rollNo;
    int marks;

    Students() {
        name = "unKnow";
    }

    Students(String n) {
        name = n;
    }

    Students(String n, int r, int m) {
        name = n;
        rollNo = r;
        marks = m;
    }

    void displayDetails(){
        System.out.println(name);
        System.out.println(rollNo);
        System.out.println(marks);
    }
}

class Employee {
    String name;
    int id;
    static String company;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    static void changeCompany(String c) {
        c = company;
    }

    void display() {
        System.out.println(name);
        System.out.println(id);
    }
}

public class Practice {
    public static void main(String[] args) {
        Employee e1 = new Employee("Ahad", 101);
        Employee.company = "TCS";
        Employee.changeCompany("Infoysis");
        e1.display();


        Employee e2 = new Employee("Rahul", 102);

        Employee.changeCompany("Infoysis");
        e2.display();

    }
}
