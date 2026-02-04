/**
 * Implement each of the 10 methods tested in JUnitTests.java. Study the tests
 * to determine how the methods should work.
 */
public class Java1Review {

	public static void main(String[] args) {

	}

	public static String main(String x) {

		return "Overloaded main method was passed \"" + x + "\".";
	}

	public static double divide(double x, double y) {

		return x / y;
	}

	public static int divide(int x, int y) {

		return x / y;

	}

	public static boolean isDivisibleBy7(int x) {

		if (x % 7 == 0) {
			return true;
		} else {
			return false;
		}

	}

	public static int findMin(int[] x) {

		int min = x[0];

		for (int i = 0; i < x.length; i++) {

			if (min > x[i]) {
				min = x[i];

			}

		}

		return min;

	}

	public static int findMin(int x, int y, int z) {

		if (x < y && x < z) {
			return x;
		} else if (y < z) {
			return y;
		} else {
			return z;
		}

	}

	public static double average(int[] x) {

		double sum = 0;
		double count = 0;

		for (int i = 0; i < x.length; i++) {

			sum += x[i];
			count++;

		}

		return sum / count;

	}

	public static void toLowerCase(String[] x) {

		for (int i = 0; i < x.length; i++) {

			x[i] = x[i].toLowerCase();

		}

	}

	public static String[] toLowerCaseCopy(String[] x) {

		String[] toLowerCase = new String[x.length];

		for (int i = 0; i < x.length; i++) {

			toLowerCase[i] = x[i].toLowerCase();

		}

		return toLowerCase;

	}

	public static void removeDuplicates(int[] x) {

		for (int i = 0; i < x.length; i++) {

			boolean duplicate = false;

			for (int j = i + 1; j < x.length; j++) {

				if (x[i] == x[j]) {
					x[j] = 0;

					duplicate = true;
				}

			}

			if (duplicate) {
				x[i] = 0;
			}

		}

	}

}
