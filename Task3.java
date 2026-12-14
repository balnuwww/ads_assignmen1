import java.util.Scanner;

/** Task 3: a^n mod m, naive (n calls) and fast (about log2 n calls). */
public class Task3 {
    static long callsNaive = 0, callsFast = 0;

    // a^n = a * a^(n-1). Here a is already reduced: 0 <= a < m
    static long powNaive(long a, long n, long m) {
        callsNaive++;
        if (n == 0) return 1 % m;                   // 1 % m handles m = 1
        long rest = powNaive(a, n - 1, m);
        return (a * rest) % m;
    }

    // a^n = (a^(n/2))^2, and one more * a if n is odd
    static long powFast(long a, long n, long m) {
        callsFast++;
        if (n == 0) return 1 % m;
        long half = powFast(a, n / 2, m);           // ONE recursive call, result reused
        long r = (half * half) % m;
        if (n % 2 == 1) r = (r * a) % m;
        return r;
    }

    static void experiment(long n) {
        callsNaive = 0; callsFast = 0;
        long a = 3, m = 1000;
        long fast = powFast(a, n, m);
        String naive;
        try {
            naive = String.valueOf(powNaive(a, n, m));
        } catch (StackOverflowError e) {
            naive = "StackOverflowError (after ~" + callsNaive + " calls)";
        }
        System.out.println("n=" + n + ": fast=" + fast + " (calls " + callsFast + "), naive=" + naive
                + (naive.startsWith("Stack") ? "" : " (calls " + callsNaive + ")"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) { System.out.println("Error: a must be an integer"); return; }
        long a = sc.nextLong();
        if (!sc.hasNextLong()) { System.out.println("Error: n must be an integer"); return; }
        long n = sc.nextLong();
        if (!sc.hasNextLong()) { System.out.println("Error: m must be an integer"); return; }
        long m = sc.nextLong();
        if (n < 0) { System.out.println("Error: n must be >= 0"); return; }
        if (m < 1 || m > 2_000_000_000L) { System.out.println("Error: m must be in [1, 2000000000]"); return; }
        a = Math.floorMod(a, m);                    // also works for negative a
        try {
            System.out.println("naive: " + powNaive(a, n, m) + " (calls: " + callsNaive + ")");
        } catch (StackOverflowError e) {
            System.out.println("naive: StackOverflowError (n is too big for this recursion)");
        }
        System.out.println("fast:  " + powFast(a, n, m) + " (calls: " + callsFast + ")");

        System.out.println("--- experiments: a=3, m=1000 ---");
        experiment(1093);        // your x
        experiment(10);
        experiment(100);
        experiment(1000);
        experiment(1_000_000);
    }
}

