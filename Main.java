class Animal {
    String name;
    double height;
    double weight;
    String color;


    public Animal(String name, double height, double weight, String color) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.color = color;
    }


    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }

    public void makeSound() {
        System.out.println(name + " makes a sound.");
    }
}


class Cow extends Animal {
    public Cow(String name, double height, double weight, String color) {
        super(name, height, weight, color); // вызов конструктора родителя
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Moo!");
    }

    @Override
    public void eat() {
        System.out.println(name + " is grazing on grass.");
    }
}


class Cat extends Animal {
    public Cat(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating fish.");
    }
}


class Dog extends Animal {
    public Dog(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating meat.");
    }
}


public class Main {
    public static void main(String[] args) {
        Cow cow = new Cow("Bessie", 1.4, 500, "Brown");
        Cat cat = new Cat("Whiskers", 0.3, 5, "Gray");
        Dog dog = new Dog("Buddy", 0.6, 20, "Black");

        cow.makeSound();
        cow.eat();
        cow.sleep();

        cat.makeSound();
        cat.eat();
        cat.sleep();

        dog.makeSound();
        dog.eat();
        dog.sleep();
    }
}
