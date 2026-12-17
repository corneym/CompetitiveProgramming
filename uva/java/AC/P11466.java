import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Vector;

/**
 * UVa 11466</br>
 * Largest Prime Divisor</br>
 * 
 * @author corneym <br/>
 *         Can have negative inputs!!! That's completely fucked up. Must allow
 *         for input = 1. Tricky case where there is only one prime divisor e.g.
 *         1024, the only prime divisor is 2, so output must be -11.
 */
public class P11466 {
	// public class Main {

	static boolean[] prime;
	static Vector<Integer> primes;

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

		// calculate primes up to 10^7
		primes = new Vector<Integer>();
		sieve(10000000);

		while (true) {
			long input = in.nextLong();
			if (input < 0) {
				input = -input;
			}
			long value = input;
			if (value == 0L) {
				break;
			}

			int primeIndex = 0;
			int primeFactor = primes.get(primeIndex);
			long maxFactor = 1L;
			int divisorCount = 0;
			while (primeIndex < primes.size() && value != 1L && (primeFactor * primeFactor <= value)) {
				primeFactor = primes.get(primeIndex);
				if (value % primeFactor == 0) {
					divisorCount++;
					while (value % primeFactor == 0) {
						value /= primeFactor;
						maxFactor = primeFactor;
					}
				}
				primeIndex++;
				if (primeIndex < primes.size()) {
					primeFactor = primes.get(primeIndex);
				}

			}

			// if value is != 1, what is left is the largest prime factor
			if (value != 1) {
				maxFactor = value;
				divisorCount++;
			}
			if (divisorCount < 2 || maxFactor == input) {
				out.println(-1);
			} else {
				out.println(maxFactor);
			}
		}
		in.close();
		out.close();
	}

	static void sieve(int N) {
		prime = new boolean[N];
		Arrays.fill(prime, true);
		prime[0] = false;
		prime[1] = false;

		for (int p = 2; p * p < N; p++) {
			if (prime[p]) {

				// cross out multiples of p starting at p * p
				for (int i = p * p; i < N; i += p) {
					prime[i] = false;
				}
			}
		}
		for (int i = 2; i < N; i++) {
			if (prime[i]) {
				primes.add(i);
			}
		}
	}
}
