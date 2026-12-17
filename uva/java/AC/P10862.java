import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigInteger;

/**
 * UVa Problem 10862</br>
 * Connect the Cable Wires</br>
 * The problem statement is slightly misleading. It wants to know how many
 * possible ways to connect, not the minimum ways. The number of combinations
 * grows in fib(2N). Must use BigInteger implementation.</br>
 * </br>
 * AC.
 *
 * @author Malcolm Corney
 * @version 0.1 - 18/12/2024
 */
public class P10862 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int N = Integer.parseInt(in.readLine());
		while (N != 0) {
			out.println(fib(2 * N));
			N = Integer.parseInt(in.readLine());
		}

		in.close();
		out.close();
	}

	static BigInteger TWO = new BigInteger("2");

	static BigInteger fib(int N) {
		BigInteger a, b, p, q;
		a = q = BigInteger.ONE;
		b = p = BigInteger.ZERO;
		while (N > 0) {
			if (N % 2 == 0) {
				BigInteger qq = q.multiply(q);
				q = TWO.multiply(p).multiply(q).add(qq);
				p = p.multiply(p).add(qq);
				N /= 2;
			} else {
				BigInteger aq = a.multiply(q);
				a = b.multiply(q).add(aq).add(a.multiply(p));
				b = b.multiply(p).add(aq);
				N -= 1;
			}
		}
		return b;
	}
}
