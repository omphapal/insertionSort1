package insertionSort;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.StringTokenizer;

/**
 * This class solves a sorting problem using Insertion Sort,
 * adapted to the fast I/O template for DSA platforms.
 *
 * Input Format:
 * T (number of test cases)
 * N (length of array)
 * N space-separated numbers
 *
 * Output Format:
 * N space-separated numbers (the sorted array)
 */
public class InsertionSortSolution {

    /**
     * This is the main entry point that handles all I/O and test cases.
     */
    public static void main(String[] args) throws IOException {
        // Use BufferedReader for fast input reading
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Use PrintWriter for fast output writing
        PrintWriter out = new PrintWriter(System.out);
    
        // Read the number of test cases
        int t = Integer.parseInt(br.readLine().trim());

        // Loop 't' times to solve each test case
        while (t-- > 0) {
            
            // --- Read Input for this Test Case ---
            
            // 1. Read the array length 'n'
            int n = Integer.parseInt(br.readLine().trim());

            // 2. Read the line of n numbers
            String line = br.readLine().trim();
            StringTokenizer st = new StringTokenizer(line);
            
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            // --- Solve the Problem ---
            // We call the sort method, which modifies the array in-place.
            insertionSort(arr);

            // --- Print the Output for this Test Case ---
            // We need to print the sorted array, with spaces.
            for (int i = 0; i < n; i++) {
                out.print(arr[i] + " ");
            }
            // Print a newline after each test case's output
            out.println();
        }

        // Flush and close the output stream *after* all test cases are done
        out.flush();
        out.close();
    }

    /**
     * This is the core logic function.
     * It sorts an array in-place using Insertion Sort.
     *
     * @param arr The array to be sorted.
     */
    private static void insertionSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return; // Already sorted or nothing to sort
        }

        int n = arr.length;
        
        // Start from the second element (index 1)
        for (int i = 1; i < n; i++) {
            
            // This is the element we want to insert.
            int key = arr[i];

            // 'j' is the index of the last element in the sorted part.
            int j = i - 1;

            // Move elements of the sorted part that are
            // greater than the key, one position to their right.
            while (j >= 0 && arr[j] > key) {
                // Shift the element to the right
                arr[j + 1] = arr[j];
                // Move to the next element on the left
                j = j - 1;
            }
            
            // Insert the key at its correct position.
            arr[j + 1] = key;
        }
    }
}
