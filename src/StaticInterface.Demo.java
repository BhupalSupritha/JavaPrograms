interface MathTools {
    static int square(int n) {
        return n * n;
    }
}

public class StaticInterfaceDemo {
    public static void main(String[] args) {
        System.out.println(MathTools.square(5));
    }
}