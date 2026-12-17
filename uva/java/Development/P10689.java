import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 00000</br>
 * </br>
 *
 * @author Malcolm Corney
 * @version 0.1 -
 */
public class P10689 {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			String[] tokens = in.readLine().split(" ");
			int a = Integer.parseInt(tokens[0]);
			int b = Integer.parseInt(tokens[1]);
			int N = Integer.parseInt(tokens[2]);
			int m = Integer.parseInt(tokens[3]);
			int mod = 1;
			while (m > 0) {
				mod *= 10;
				m--;
			}
			out.println(fib(a, b, N, mod));
		}
		in.close();
		out.close();
	}

	static long fibLin(int a, int b, int N, int mod) {
		if (N == 0)
			return a;
		if (N == 1)
			return b;
		long fibNminus2 = a;
		long fibNminus1 = b;
		long fibN = 1;
		for (int i = 1; i < N; i++) {
			fibN = (fibNminus2 + fibNminus1) % mod;
			fibNminus2 = fibNminus1;
			fibNminus1 = fibN;
		}
		return fibN;
	}

	static long fib(long a, long b, long N, long mod) {
		long p, q;
		q = 1;
		p = 0;
		while (N > 0) {
			if (N % 2 == 0) {
				long qq = (q * q) % mod;
				q = (2 * p * q + qq) % mod;
				p = (p * p + qq) % mod;
				N /= 2;
			} else {
				long aq = (a * q) % mod;
				a = (b * q + aq + a * p) % mod;
				b = (b * p + aq) % mod;
				N -= 1;
			}
		}
		return b;
	}

}
