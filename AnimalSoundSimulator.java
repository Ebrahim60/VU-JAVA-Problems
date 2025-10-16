/*Create an abstract class Animal with an abstract method makeSound().
Implement subclasses Dog, Cat, and Cow. */

package LabPractice;

abstract class Animal {
    abstract void makeSound();
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Dog says: Woof Woof!");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("Cat says: Meow Meow!");
    }
}

class Cow extends Animal {
    void makeSound() {
        System.out.println("Cow says: Moo Moo!");
    }
}

public class AnimalSoundSimulator {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();
        Animal cow = new Cow();

        dog.makeSound();
        cat.makeSound();
        cow.makeSound();
    }
}
