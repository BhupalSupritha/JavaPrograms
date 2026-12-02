abstract class Animal {
    abstract void sound();

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) {
        // Animal a = new Animal(); // Error: cannot instantiate abstract class

        Animal a = new Dog();
        a.sound();
        a.sleep();
    }
}