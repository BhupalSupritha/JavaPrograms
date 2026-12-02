class Student {
    String name;
    int age;

    Student() {
        name = "Unknown";
        age = 0;
    }

    Student(String n) {
        name = n;
        age = 0;
    }

    Student(String n, int a) {
        name = n;
        age = a;
    }

    public static void main(String[] args) {

        Student S1 = new Student();
        Student S2 = new Student("Supritha");
        Student S3 = new Student("Sufiyan", 20);

        System.out.println("Name: " + S1.name);
        System.out.println("Age: " + S1.age);

        System.out.println("Name: " + S2.name);
        System.out.println("Age: " + S2.age);

        System.out.println("Name: " + S3.name);
        System.out.println("Age: " + S3.age);
    }
}