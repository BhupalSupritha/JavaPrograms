class Employee {
    void calculateSalary() {
        System.out.println("Calculating employee salary");
    }
}

class Developer extends Employee {
    @Override
    void calculateSalary() {
        System.out.println("Calculating developer salary");
    }
}

class Manager extends Employee {
    @Override
    void calculateSalary() {
        System.out.println("Calculating manager salary");
    }

    public static void main(String[] args) {
        Developer d = new Developer();
        Manager m = new Manager();
        d.calculateSalary();
        m.calculateSalary();
    }
}