class A {
    void show() {
        System.out.println("Static Binding");
    }

    public static void main(String args[]) {
        A obj = new A();
        obj.show();
    }
}