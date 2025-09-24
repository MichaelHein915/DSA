import java.util.Scanner;

public class RecursionExercises {

	private static final Scanner SCANNER = new Scanner(System.in);

	/**
	 * Computes the function:
	 * f(n) = 1, if n < 4
	 * f(n) = f(n/2) + f(n/4), otherwise (using integer division)
	 */
	public static int f(int n) {
		int result = 0;
		if (n < 4) {
			result = 1;
		} else {
			result = f(n / 2) + f(n / 4);
		}
		return result;
	}

	// 2) Three different recursive methods to compute the sum of integers in an array

	/**
	 * Sum by recursing forward over index from left to right.
	 */
	public static int sumForward(int[] values) {
		return sumForward(values, 0);
	}

	private static int sumForward(int[] values, int index) {
		if (index >= values.length) {
			return 0;
		}
		return values[index] + sumForward(values, index + 1);
	}

	/**
	 * Sum by recursing backward from right to left.
	 */
	public static int sumBackward(int[] values) {
		return sumBackward(values, values.length - 1);
	}

	private static int sumBackward(int[] values, int index) {
		if (index < 0) {
			return 0;
		}
		return values[index] + sumBackward(values, index - 1);
	}

	/**
	 * Sum using divide-and-conquer on a half-open range [start, end).
	 */
	public static int sumDivideAndConquer(int[] values) {
		return sumDivideAndConquer(values, 0, values.length);
	}

	private static int sumDivideAndConquer(int[] values, int startInclusive, int endExclusive) {
		if (startInclusive >= endExclusive) {
			return 0;
		}
		if (endExclusive - startInclusive == 1) {
			return values[startInclusive];
		}
		int mid = startInclusive + (endExclusive - startInclusive) / 2;
		int leftSum = sumDivideAndConquer(values, startInclusive, mid);
		int rightSum = sumDivideAndConquer(values, mid, endExclusive);
		return leftSum + rightSum;
	}

	// 3) Recursive method that returns the largest value in an array

	/**
	 * Finds the maximum element using divide-and-conquer on a half-open range [start, end).
	 * Throws IllegalArgumentException for empty arrays.
	 */
	public static int maxRecursive(int[] values) {
		if (values == null || values.length == 0) {
			throw new IllegalArgumentException("Array must not be null or empty");
		}
		return maxRecursive(values, 0, values.length);
	}

	private static int maxRecursive(int[] values, int startInclusive, int endExclusive) {
		if (endExclusive - startInclusive == 1) {
			return values[startInclusive];
		}
		int mid = startInclusive + (endExclusive - startInclusive) / 2;
		int leftMax = maxRecursive(values, startInclusive, mid);
		int rightMax = maxRecursive(values, mid, endExclusive);
		return Math.max(leftMax, rightMax);
	}

	// 4) Recursive input method that asks for integer in [1, 10]

	/**
	 * Recursively prompts the user until an integer in [1, 10] is entered.
	 */
	public static int readIntOneToTen() {
		System.out.print("Enter an integer between 1 and 10 (inclusive): ");
		String line = SCANNER.nextLine();
		try {
			int value = Integer.parseInt(line.trim());
			if (value >= 1 && value <= 10) {
				return value;
			}
			System.out.println("Out of range. Try again.");
			return readIntOneToTen();
		} catch (NumberFormatException ex) {
			System.out.println("Invalid number. Try again.");
			return readIntOneToTen();
		}
	}

	// 5) Recursive method that displays a portion of a given array backward

	/**
	 * Prints the array slice [start, end) backward, elements separated by spaces, then a newline.
	 */
	public static void printArraySliceBackward(int[] values, int startInclusive, int endExclusive) {
		if (startInclusive < 0 || endExclusive > values.length || startInclusive > endExclusive) {
			throw new IllegalArgumentException("Invalid slice bounds");
		}
		printArraySliceBackwardHelper(values, startInclusive, endExclusive - 1);
		System.out.println();
	}

	private static void printArraySliceBackwardHelper(int[] values, int startInclusive, int index) {
		if (index < startInclusive) {
			return;
		}
		System.out.print(values[index]);
		if (index > startInclusive) {
			System.out.print(" ");
		}
		printArraySliceBackwardHelper(values, startInclusive, index - 1);
	}

	/** Convenience: prints the entire array backward. */
	public static void printArrayBackward(int[] values) {
		printArraySliceBackward(values, 0, values.length);
	}

	// 6) Recursive method that displays a string backward (optionally a slice)

	/**
	 * Prints the string slice [start, end) backward, then a newline.
	 */
	public static void printStringSliceBackward(String text, int startInclusive, int endExclusive) {
		if (text == null) {
			throw new IllegalArgumentException("text must not be null");
		}
		if (startInclusive < 0 || endExclusive > text.length() || startInclusive > endExclusive) {
			throw new IllegalArgumentException("Invalid slice bounds");
		}
		printStringSliceBackwardHelper(text, startInclusive, endExclusive - 1);
		System.out.println();
	}

	private static void printStringSliceBackwardHelper(String text, int startInclusive, int index) {
		if (index < startInclusive) {
			return;
		}
		System.out.print(text.charAt(index));
		printStringSliceBackwardHelper(text, startInclusive, index - 1);
	}

	/** Convenience: prints the entire string backward. */
	public static void printStringBackward(String text) {
		printStringSliceBackward(text, 0, text.length());
	}

	public static void main(String[] args) {
		// 1) Demo f(16)
		int f16 = f(16);
		System.out.println("f(16) = " + f16); // Expected 5

		// 2) Demo sums
		int[] sample = {3, -1, 4, 1, 5};
		System.out.println("sumForward = " + sumForward(sample));
		System.out.println("sumBackward = " + sumBackward(sample));
		System.out.println("sumDivideAndConquer = " + sumDivideAndConquer(sample));

		// 3) Demo max
		System.out.println("maxRecursive = " + maxRecursive(sample));

		// 5) Demo array slice backward (portion)
		System.out.print("Array slice [1,4) backward: ");
		printArraySliceBackward(sample, 1, 4); // prints: 1 4 -1

		// 6) Demo string backward
		System.out.print("String backward: ");
		printStringBackward("recursion"); // prints: noisrucer

		// 4) Input demo is available but commented to avoid blocking automated runs
		// int valid = readIntOneToTen();
		// System.out.println("You entered: " + valid);
	}
}

