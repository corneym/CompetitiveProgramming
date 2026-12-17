import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 00524</br>
 * Prime Ring Problem</br>
 * Make a cycle of numbers from 1 to N where paths are based on current number +
 * next number being prime. Needs backtracking algorithm.</br>
 * AC!
 *
 * @author Malcolm Corney
 * @version 0.1 - 14/11/2024
 */
public class P00524 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

		String line;
		test = 1;
		while ((line = in.readLine()) != null) {
			N = Integer.parseInt(line);
			int start = 1;
			int depth = 1;
			used = new boolean[N];
			ring = new int[N];
			used[start - 1] = true;
			ring[depth - 1] = 1;
			found = false;
			solve(start, depth);
			test++;
		}

		in.close();
		out.close();
	}

	static PrintWriter out = new PrintWriter(System.out);
	static boolean found = false;
	static boolean[] used;
	static int[] ring;
	static int test;
	static int N;

	static void solve(int val, int depth) {
		int next;
		if (depth == N) {
			if (isPrime(val + 1)) {
				ring[depth - 1] = val;
				if (!found) {
					if (test > 1) {
						out.println();
					}
					out.printf("Case %d:%n", test);
					found = true;
				}
				for (int i = 0; i < N; i++) {
					if (i > 0)
						out.print(" ");
					out.print(ring[i]);
				}
				out.println();
			}
		} else {
			for (int i = 1; i <= N; i++) {
				if (!used[i - 1]) {
					next = i + val;
					if (isPrime(next)) {
						used[i - 1] = true;
						ring[depth - 1] = val;
						solve(i, depth + 1);
						used[i - 1] = false;
					}
				}
			}
		}
	}

	static boolean isPrime(int value) {
		for (int i = 2; i * i <= value; i++) {
			if (value % i == 0) {
				return false;
			}
		}
		return true;
	}
}
