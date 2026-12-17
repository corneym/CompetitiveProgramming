
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;

/**
 * UVa Problem P10533</br>
 * ...</br>
 * 
 * @author Malcolm Corney
 * @version 0.1 -
 */
public class P10533 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P10533().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);

		int MAX = 1000001;
//		int MAX = 101;
		boolean[] prime = new boolean[MAX + 1];
		Arrays.fill(prime, true);
		prime[0] = false;
		prime[1] = false;
		for (int p = 2; (long) p * p <= MAX; p++) {
			if (prime[p]) {
				for (long j = (long) p * p; j < MAX; j += p) {
					prime[(int) j] = false;
				}
			}
		}
		int[] count = new int[MAX + 1];
		for (int i = 2; i < MAX; i++) {
			count[i + 1] = count[i];
			if (prime[i]) {
				if (prime[sumDigits(i)]) {
					count[i + 1]++;
				}
			}
		}
//		System.out.println(Arrays.toString(prime));
//		System.out.println(Arrays.toString(count));
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			String[] tokens = in.readLine().split(" ");
			int lo = Integer.parseInt(tokens[0]);
			int hi = Integer.parseInt(tokens[1]);
			out.println(count[hi] - count[lo - 1]);
		}

		in.close();
		out.close();
	}

	int sumDigits(int val) {
		int total = 0;
		while (val > 0) {
			total += val % 10;
			val /= 10;
		}
		return total;
	}
}
