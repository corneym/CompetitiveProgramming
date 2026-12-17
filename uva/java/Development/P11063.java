import java.io.PrintWriter;
import java.util.Scanner;

/**
 * UVa Problem 11063</br>
 * B2-Sequence</br>
 * Check if all pairs of numbers in the sequence result in a unique number. AC
 * after many checks for waht a B2 sequence actually is.
 *
 * @author Malcolm Corney
 * @version 0.1 - 27/11/2024
 */
public class P11063 {
//public class Main {

	public static void main(String[] args) throws Exception {
		Scanner in = new Scanner(System.in);
		PrintWriter out = new PrintWriter(System.out);

		int test = 1;
		while (in.hasNextInt()) {
			int N = in.nextInt();
			boolean ok = N > 1;
			int[] values = new int[N];
			for (int i = 0; i < N; i++) {
				values[i] = in.nextInt();
				ok = ok & values[i] > 0;
			}
			boolean[] used = new boolean[20001];
			for (int i = 0; ok && i < N; i++) {
				if (values[i] < 0) {
					ok = false;
				}
				if (i > 0 && values[i - 1] >= values[i]) {
					ok = false;
				}
				for (int j = i; ok && j < N; j++) {
					int sum = values[i] + values[j];
					ok = !used[sum];
					used[sum] = true;
				}
			}
			if (ok) {
				out.printf("Case #%d: It is a B2-Sequence.%n%n", test);
			} else {
				out.printf("Case #%d: It is not a B2-Sequence.%n%n", test);
			}
			test++;
		}

		in.close();
		out.close();
	}
}
