import java.util.Scanner;

/** Task 1: sum of digits of n written in base b (recursive, with call counter). */
public class Task1 {
    static long calls = 0;

    static long digitSum(long n, int base) {
        calls++;
        if (n == 0) return 0;                       // base case: no digits left
        return n % base + digitSum(n / base, base); // last digit + sum of the rest
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) { System.out.println("Error: n must be an integer"); return; }
        long n = sc.nextLong();
        if (!sc.hasNextInt()) { System.out.println("Error: base must be an integer"); return; }
        int base = sc.nextInt();
        if (n < 0) { System.out.println("Error: n must be >= 0"); return; }
        if (base < 2) { System.out.println("Error: base must be >= 2"); return; }
        System.out.println(digitSum(n, base));
        System.out.println("calls: " + calls);
    }
}
