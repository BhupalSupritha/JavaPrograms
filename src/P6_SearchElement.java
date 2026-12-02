public class P6_SearchElement {
    public static void main(String[] args) {
        int[] arr = {5, 8, 2, 9, 1};
        int target = 9, index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        System.out.println(index == -1 ? "Not found" : "Found at index " + index);
    }
}