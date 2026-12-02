class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Student S1 = new Student("Rahul", 20);
        Student S2 = new Student("Priya", 21);

        S1.display();
        S2.display();
    }
}