import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 00974</br>
 * Kaprekar Numbers</br>
 * Precalculate the Kaprekar Numbers (numbers which when square can be split so
 * that the split in digits adds to the initial number). Then output those in a
 * range.
 *
 * @author Malcolm Corney
 * @version 0.1 - 30/11/2024
 */
public class P00974 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int[] kaprekarN = new int[1000];
		int N = 0;
		for (int i = 2; i <= 40000; i++) {
			if (kaprekar(i)) {
				kaprekarN[N++] = i;
			}
		}
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			if (t > 1) {
				out.println();
			}
			String[] tokens = in.readLine().split(" ");
			int low = Integer.parseInt(tokens[0]);
			int high = Integer.parseInt(tokens[1]);
			int count = 0;
			out.printf("case #%d%n", t);
			for (int i = 0; i < N; i++) {
				if (kaprekarN[i] > high) {
					break;
				}
				if (kaprekarN[i] >= low && kaprekarN[i] <= high) {
					count++;
					out.println(kaprekarN[i]);
				}
			}
			if (count == 0) {
				out.println("no kaprekar numbers");
			}
		}

		in.close();
		out.close();
	}

	static boolean kaprekar(int N) {
		boolean ok = true;
		long value = N * N;
		if (value < 10) {
			return false;
		}
		int divisor = 10;
		while (divisor < value) {
			long quotient = value / divisor;
			long remainder = value % divisor;
//			if (N == 38962) {
//				System.out.printf("N = %d, N^2 = %d, quotient = %d, remainder = %d%n", N, value, quotient, remainder);
//			}
			if (quotient + remainder == N && quotient != 0 && remainder != 0) {
//				System.out.printf("N = %d, N^2 = %d, quotient = %d, remainder = %d%n", N, value, quotient, remainder);
				return true;
			}
			divisor *= 10;
		}
		return false;
	}
}
