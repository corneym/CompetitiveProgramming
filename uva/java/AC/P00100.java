import java.io.IOException;
import java.util.Scanner;

/**
 * UVa Problem 100 - The 3N + 1 problem
 * https://onlinejudge.org/external/1/100.pdf
 * 
 * The solution is to brute force the result. Optimisations using a map to track
 * previous values take too much time to run - probably due to scanning through
 * Map multiple times.
 * </p>
 * Specification says 1 to 10,000. 1 to 999,999 inclusive is possible. Inputs
 * can contain whitespace of more than one space between the numbers
 * (String.split() with only single space resulted in RunTimeError. Using regex
 * for split "\\s+" gave correct answer.). Scanner.nextInt() worked fine without
 * much time penalty.
 * </p>
 * Recursion is a useful approach for storing all previous values but when
 * largest value gets close to upper bound of problem space, the runtime stack
 * overflows.
 * 
 */
public class P00100 {
//public class Main {

	public static void main(String[] args) throws IOException {

		new P00100().run();
//		new Main().run();
	}

	int[] steps;

	private void run() throws IOException {

		steps = new int[1000001];
		steps[1] = 1;

		Scanner in = new Scanner(System.in);
		int start = 0, end = 0, tmp = 0;

		while (in.hasNextInt()) {

			start = in.nextInt();
			end = in.nextInt();
			System.out.printf("%d %d ", start, end);
			if (start > end) {
				tmp = start;
				start = end;
				end = tmp;
			}

			int max = 0;
			for (int N = start; N <= end; N++) {
				if (steps[N] == 0) {
					steps[N] = count(N);
				}
				if (steps[N] > max) {
					max = steps[N];
				}
			}
			System.out.printf("%d%n", max);
		}
		in.close();
	}

	int count(int N) {
		int chain = 1;
		while (N > 1) {

			// Check to see if N has been seen before. With this approach, only smaller N's
			// will be found. Because the value of N can go outside the range of N's we are
			// interested in, it is necessary to just keep counting when N goes outside the
			// range, rather than taking the number of steps so far plus the known value for
			// the smaller N.
			if (N < 1000000 && steps[N] < 0) {
				chain = chain + steps[N];
				break;
			} else {
				if (N % 2 == 0) {
					N = N / 2;
				} else {
					N = N * 3 + 1;
				}
				chain++;
			}
		}
		return chain;
	}
}
