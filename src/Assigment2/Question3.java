import java.util.Arrays;

public class Q3_RemoveSpecific {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 30, 50};
        int target = 30;
        int count = 0;

        for (int num : arr) {
            if (num == target) count++;
        }

        int[] newArr = new int[arr.length - count];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (arr[i] != target) {
                newArr[j++] = arr[i];
            }
        }

        System.out.println("Original Array: " + Arrays.toString(arr));
        System.out.println("After removing " + target + ": " + Arrays.toString(newArr));
    }
}
