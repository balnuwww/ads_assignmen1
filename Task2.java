import java.util.Scanner;

/** Task 2: maximum of an array (divide and conquer, depth ~ log n, so no stack overflow). */
public class Task2 {
    static long calls = 0;

    static long max(long[] a, int lo, int hi) {
        calls++;
        if (lo == hi) return a[lo];                 // base case: one element
        int mid = (lo + hi) >>> 1;
        long left = max(a, lo, mid);
        long right = max(a, mid + 1, hi);
        return Math.max(left, right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Error: array is empty, maximum is undefined"); return; }
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {               // loop only for reading the input
            if (!sc.hasNextLong()) { System.out.println("Error: expected " + n + " integers"); return; }
            a[i] = sc.nextLong();
        }
        System.out.println(max(a, 0, n - 1));
        System.out.println("calls: " + calls);
    }
}
