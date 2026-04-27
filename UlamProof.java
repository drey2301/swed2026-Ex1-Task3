public class UlamProof {

    /**
     * Runs the Ulam/Collatz sequence from n until it reaches 1.
     * Returns the number of steps taken.
     */
    public static long ulamSteps(long n) {
        long steps = 0;
        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;          // even: divide by 2
            } else {
                n = 3 * n + 1;     // odd: multiply by 3, add 1
            }
            steps++;
        }
        return steps;
    }

    public static void main(String[] args) {
        int LIMIT = 1_000_000;
        long maxSteps = 0;
        long maxN = 0;

        // Verify every n from 1 to 999,999
        for (int n = 1; n < LIMIT; n++) {
            long steps = ulamSteps(n);
            if (steps > maxSteps) {
                maxSteps = steps;
                maxN = n;
            }
        }

        System.out.println("✓ All values 1 ≤ n < 1,000,000 terminate at 1.");
        System.out.println("Longest sequence: n = " + maxN + " with " + maxSteps + " steps.");
    }
}