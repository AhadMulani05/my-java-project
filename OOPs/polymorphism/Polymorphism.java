package polymorphism;

class Area {
    void calculator(int side){
        System.out.println("Square Area: " + side * side);
    }

    void calculator(int length, int breadth) {
        System.out.println("ReactAngle Area: " + length * breadth);
    }

    void calculator(double radius) {
        System.out.println("Area of Circle: " + 3.14 * radius * radius);
    }
}

class Parent {
    void show() {
        System.out.println("Parent class");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child Class");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
       Parent p = new Child();
       p.show();
    }
}
