public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();       // Inherited from Animal
        dog.bark();
    }
}

class Animal {
    public void eat() {
        System.out.println("The dog is eating.");
    }
}

class Dog extends Animal {
    public void bark() {
        System.out.println("The dog barks.");
    }
}
