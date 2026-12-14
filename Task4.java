import java.util.Scanner;

/** Task 4: G(0)=p, G(1)=q, G(n)=G(n-1)+G(n-2) without storing results. */
public class Task4 {
    static long calls = 0, callsFast = 0;

    static long G(int n, long p, long q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return Math.addExact(G(n - 1, p, q), G(n - 2, p, q));
    }

    // Faster version, still no storing: a = G(k), b = G(k+1), one call per step
    static long gFast(int n, long a, long b) {
        callsFast++;
        if (n == 0) return a;
        return gFast(n - 1, b, Math.addExact(a, b));
    }

    static long num(String t) {                     // accepts both "5" and "p=5"
        return Long.parseLong(t.contains("=") ? t.substring(t.indexOf('=') + 1) : t);
    }

    static void callsFor(int n) {
        calls = 0;
        G(n, 0, 1);
        System.out.println("n=" + n + ": calls = " + calls);
    }

    static void printG20(long p, long q) {
        calls = 0;
        System.out.println("G(20) for p=" + p + ", q=" + q + " = " + G(20, p, q));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long p, q; int n;
        try {
            p = num(sc.next()); q = num(sc.next()); n = (int) num(sc.next());
        } catch (Exception e) {
            System.out.println("Error: expected three integers: p q n");
            return;
        }
        if (n < 0) { System.out.println("Error: n must be >= 0"); return; }
        if (n > 40) {
            System.out.println("Error: n > 40 is too slow for the naive version (exponential calls)");
            return;
        }
        try {
            System.out.println(G(n, p, q) + " (calls: " + calls + ")");
            System.out.println("fast version: " + gFast(n, p, q) + " (calls: " + callsFast + ")");
        } catch (ArithmeticException e) {
            System.out.println("Error: result does not fit in long");
            return;
        }
        System.out.println("--- experiments ---");
        printG20(0, 1);
        printG20(2, 5);
        callsFor(5);
        callsFor(10);
        callsFor(15);
        callsFor(20);
    }
}
