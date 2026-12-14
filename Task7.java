import java.util.Arrays;
import java.util.Scanner;

/** Task 7 (v = 3): all subsets of an array. For every element: skip it or take it. */
public class Task7 {
    static long calls = 0, count = 0;
    static boolean print = true;

    static void subsets(String[] a, int i, String cur) {
        calls++;
        if (i == a.length) {                        // base case: decision made for every element
            count++;
            if (print) System.out.print("{" + cur + "} ");
            return;
        }
        subsets(a, i + 1, cur);                     // skip a[i]
        subsets(a, i + 1, cur.isEmpty() ? a[i] : cur + "," + a[i]); // take a[i]
    }

    static void experiment(int n) {
        String[] a = new String[n];
        Arrays.setAll(a, i -> String.valueOf(i + 1));
        calls = 0; count = 0; print = false;
        subsets(a, 0, "");
        System.out.println("n=" + n + ": subsets = " + count + ", calls = " + calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine().trim() : "";
        String[] a = line.isEmpty() ? new String[0] : line.split("\\s+");
        if (a.length > 20) { System.out.println("Error: more than 20 elements (2^n subsets is too many)"); return; }
        subsets(a, 0, "");
        System.out.println();
        System.out.println("calls: " + calls);

        System.out.println("--- experiments ---");
        experiment(3);
        experiment(5);
        experiment(10);
        experiment(15);
    }
}

