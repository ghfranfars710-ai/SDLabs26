import java.util.Arrays;

public class Q1_CloneArray {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};
        int[] cloned = original.clone();

        System.out.println("Original Array: " + Arrays.toString(original));
        System.out.println("Cloned Array:   " + Arrays.toString(cloned));
    }
}
