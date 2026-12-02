public class Demo {

    static int Square(int n) {
        return n * n;
    }

    public static void main(String[] args) {

        int number = 5;

        if (number % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        int ans = Square(number);

        System.out.println("Square = " + ans);
    }
}