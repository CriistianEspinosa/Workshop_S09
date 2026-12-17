import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class DynamicBinarySearch {

    // Generates a sorted array of 'size' elements
    public static int[] generateSortedArray(int size, int minStep, int maxStep) {
        Random random = new Random();
        int[] arr = new int[size];
        int current = random.nextInt(10) + 1; // starting value between 1 and 10

        for (int i = 0; i < size; i++) {
            arr[i] = current;
            int step = random.nextInt(maxStep - minStep + 1) + minStep;
            current += step;
        }
        return arr;
    }

    // Standard binary search returning the index or -1 if not found
    public static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        int comparisons = 0;

        while (start <= end) {
            comparisons++;
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                System.out.println("Comparisons made: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter dataset size (e.g., 10): ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Please enter a number greater than 0.");
            scanner.close();
            return;
        }

        // Generate a sorted dataset with steps between 1 and 5
        int[] dataset = generateSortedArray(size, 1, 5);

        // Display the generated array (capped at 100 elements to keep console readable)
        if (size <= 100) {
            System.out.println("Generated array: " + Arrays.toString(dataset));
        } else {
            System.out.println("Array is large (" + size + " elements). First 20: "
                    + Arrays.toString(Arrays.copyOf(dataset, 20)));
        }

        // Pick an existing value from the generated dataset as a sample target
        int target = dataset[size / 2];

        System.out.println("Target to search: " + target);
        int index = binarySearch(dataset, target);

        if (index != -1) {
            System.out.println("Found " + target + " at index " + index + " (out of " + dataset.length + " elements).");
        } else {
            System.out.println(target + " was not found in the dataset.");
        }

        scanner.close();
    }
}
