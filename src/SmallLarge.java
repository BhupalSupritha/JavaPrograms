public class SmallLarge {
    public static void main(String[] args) {
        int a[] = {10, 20, 50, 40, 50};
        int small = a[0];
        int large = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] < small) {
                small = a[i];
            }
            if (a[i] > large) {
                large = a[i];
            }
        }

        System.out.println("Smallest element: " + small);
        System.out.println("Largest element: " + large);
    }
}