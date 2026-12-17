
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P10450</br>
 * World Cup Noise</br>
 * Calculate the number of N-digit bit sequences with no successive 1's.
 * Apparently this is Fibonacci sequence of Fib(N+2).</br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 12/12/2024
 */
public class P10450 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P10450().run();
//		new Main().run();
	}

	long fib(long N) {
		long a, b, p, q;
		a = q = 1;
		b = p = 0;
		while (N > 0) {
			if (N % 2 == 0) {
				long qq = q * q;
				q = 2 * p * q + qq;
				p = p * p + qq;
				N /= 2;
			} else {
				long aq = a * q;
				a = b * q + aq + a * p;
				b = b * p + aq;
				N -= 1;
			}
		}
		return b;
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			int N = 2 + Integer.parseInt(in.readLine());
			out.printf("Scenario #%d:%n%d%n%n", t, fib(N));
		}
		in.close();
		out.close();
	}
}
