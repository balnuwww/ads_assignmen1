import java.util.Scanner;

/** Task 6: Tower of Hanoi. */
public class Task6 {
    static long calls = 0, moves = 0;
    static boolean print = true;
    static long[] perDisk = new long[64];           // how many times each disk moved

    static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 1) {                               // base case: one disk
            move(1, from, to);
            return;
        }
        hanoi(n - 1, from, via, to);                // 1) n-1 disks to the spare peg
        move(n, from, to);                          // 2) the biggest disk
        hanoi(n - 1, via, to, from);                // 3) n-1 disks on top of it
    }

    static void move(int disk, char from, char to) {
        moves++;
        perDisk[disk]++;
        if (print) System.out.println("disk " + disk + ": " + from + " -> " + to);
    }

    static void reset(boolean p) {
        calls = 0; moves = 0; print = p; java.util.Arrays.fill(perDisk, 0);
    }

    static void table(int k) {                      // recursive table for n = 1..6
        if (k > 6) return;
        reset(false);
        hanoi(k, 'A', 'C', 'B');
        System.out.println("n=" + k + ": moves = " + moves + ", calls = " + calls);
        table(k + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = sc.nextInt();
        if (n < 0) { System.out.println("Error: n must be >= 0"); return; }
        if (n > 25) { System.out.println("Error: n > 25 is too large (2^n moves)"); return; }
        reset(n <= 20);                             // do not print millions of lines
        if (n >= 1) hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);

        System.out.println("--- experiments ---");
        table(1);
        reset(false);
        hanoi(10, 'A', 'C', 'B');
        System.out.println("n=10: disk 3 moved " + perDisk[3] + " times");
    }
}
