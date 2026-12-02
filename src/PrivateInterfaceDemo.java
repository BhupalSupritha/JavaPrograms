interface Greeting {
    default void sayHello() {
        printMessage("Hello!");
    }

    private void printMessage(String message) {
        System.out.println(message);
    }
}

class Student implements Greeting {
}

public class PrivateInterfaceDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.sayHello();
    }
}