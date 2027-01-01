import java.util.Arrays;
import java.util.Random;

public class Q2_RemoveRandom {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Random rand = new Random();
        int randomIndex = rand.nextInt(arr.length);

        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != randomIndex) {
                newArr[j++] = arr[i];
            }
        }

        System.out.println("Original Array:  " + Arrays.toString(arr));
        System.out.println("Removed Element: " + arr[randomIndex] + " (at index " + randomIndex + ")");
        System.out.println("New Array:       " + Arrays.toString(newArr));
    }
}
