class Student {
    String name;
    int age;

    void study() {
        System.out.println(name + " is Studying");
    }

    void displayDetails() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student S1 = new Student();

        S1.name = "Supritha";
        S1.age = 20;

        S1.displayDetails();
        S1.study();

        Student S2 = new Student();

        S2.name = "Sufiyan";
        S2.age = 20;

        S2.displayDetails();
        S2.study();
    }
}