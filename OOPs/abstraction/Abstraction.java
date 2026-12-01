package abstraction;

abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {

    void sound() {
        System.out.println("Dog is Barking");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat is meow");
    }
}

interface Camera {
    default void takePhoto() {
        System.out.println("Taking Photo");
    }
}

interface MusicPlayer {
    default void playMusic() {
        System.out.println("Playing music");
    }
}

class SmartPhone implements Camera, MusicPlayer {

}

public class Abstraction {
    public static void main(String[] args) {
        SmartPhone s = new SmartPhone();
        s.takePhoto();
        s.playMusic();
    }
}
