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

class BankAccount {
    int accountNumber;
    int balance;

    final void displayAccount() {
        System.out.println(accountNumber + " " + balance);
    }
}

public class Practice
 {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();

        b.accountNumber = 123456;
        b.balance = 50000;

        b.displayAccount();
    }
}
