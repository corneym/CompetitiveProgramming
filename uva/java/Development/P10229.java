import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P10229.java</br>
 * Modular Fibonacci</br>
 * Seeing as N can be up to 2^31, to calculate the Nth Fibonacci number, the
 * matrix multiplication method can be used. THis can be reduced to calculating
 * F(N) based on whether N is even or odd.</br>
 * F(2N) = F(N) * (F(N) + 2 * F(N-1))</br>
 * F(2N - 1) = (F(N)^2 + F(N-1)^2)</br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 12/12/2024
 */
public class P10229 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P10229().run();
//		new Main().run();
	}

	long fib(long N, long mod) {
		long a, b, p, q;
		a = q = 1L;
		b = p = 0L;
		while (N > 0) {
			if (N % 2 == 0) {
				long qq = (q * q) % mod;
				q = ((((2 * p) % mod) * q % mod) + qq % mod);
				p = (((p * p) % mod) + qq % mod);
				N /= 2;
			} else {
				long aq = (a * q) % mod;
				a = (((((b * q) % mod) + aq) % mod) + ((a * p) % mod)) % mod;
				b = (((b * p) % mod) + aq) % mod;
				N -= 1;
			}
		}
		return b;
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			long N = Long.parseLong(tokens[0]);
			long M = Long.parseLong(tokens[1]);
			long mod = 1;
			for (int i = 0; i < M; i++) {
				mod *= 2;
			}
			out.println(fib(N, mod));
		}
		in.close();
		out.close();
	}
}
