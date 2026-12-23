import java.util.Arrays;
import java.util.Collections;

/**
 * Tester for the ArrayCruncher problem set
 *
 * @author Peter Lifland
 * @version 2026-12
 */
public class ArrayCruncherTester
{
    public static final double EPSILON = 0.00000000001;

    public static void main(String[] args)
    {
        int testsPassed = 0;
        int[] values = {-2, 5, 5, 3, 2, 2};
        int[] trickyValues = {-10, -12, Integer.MAX_VALUE, 1000000000, 13, 1};

        ArrayCruncher a = new ArrayCruncher(values);
        System.out.println("\nCreated an normal ArrayCruncher: " + a);

        ArrayCruncher b = new ArrayCruncher(trickyValues);
        System.out.println("Created a tricky ArrayCruncher: " + b + "\n");

        System.out.print("Calling getMean() on normal...");
        double mean = a.getMean();
        if (Math.abs(mean - 15.0 / 6) < EPSILON)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %.2f, got %.2f\n\n", 15.0 / 6, mean);
        }

        System.out.print("Calling getMaximum() on normal...");
        int max = a.getMaximum();
        if (max == 5)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %d, got %d\n\n", 5, max);
        }

        System.out.print("Calling getMaximum() on tricky...");
        max = b.getMaximum();
        if (max == Integer.MAX_VALUE)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %d, got %d\n\n", Integer.MAX_VALUE, max);
        }

        System.out.print("Calling countOdds() on normal...");
        int odds = a.countOdds();
        if (odds == 3)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %d, got %d\n\n", 3, odds);
        }

        System.out.print("Calling detectPerfectSquares() on normal...");
        boolean hasSquare = a.detectPerfectSquares();
        if (!hasSquare)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected false, got true\n\n");
        }

        System.out.print("Calling detectPerfectSquares() on tricky...");
        hasSquare = b.detectPerfectSquares();
        if (hasSquare)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected true, got false\n\n");
        }

        System.out.print("Calling reverse() on normal...");
        a.reverse();
        int[] reversed = {2,2,3,5,5,-2};
        if (Arrays.toString(reversed).equals(a.toString()))
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %s, got %s\n\n", Arrays.toString(reversed), a.toString());
        }

        System.out.print("Calling getSecondLargest() on normal...");
        max = a.getSecondLargest();
        if (max == 5)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %d, got %d\n\n", 5, max);
        }

        System.out.print("Calling getSecondLargest() on tricky...");
        max = b.getSecondLargest();
        if (max == 1000000000)
            System.out.println("PASSED\n");
        else
        {
            System.out.println("FAILED");
            System.out.printf("Expected %d, got %d\n\n", 1000000000, max);
        }
    }
}
