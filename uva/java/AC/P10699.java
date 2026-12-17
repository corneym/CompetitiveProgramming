import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * UVa 10699</br>
 * Count the factors</br>
 * 
 * @author corneym - 10/11/14<br/>
 *         Sieve to get primes up to 1,000,000. Use primes as divisors of
 *         values.
 * 
 */
public class P10699 {
	// public class Main {

	static ArrayList<Integer> primes;
	static int MAX = 1000000;

	public static void main(String[] args) {
		primes = new ArrayList<Integer>();
		sieve(MAX);

		Scanner in = new Scanner(System.in);
		while (true) {
			int N = in.nextInt();
			if (N == 0) {
				break;
			}
			System.out.printf("%d : ", N);
			int idx = 0;
			int factorCount = 0;
			int currentFactor = primes.get(idx);
			while (N != 1 && idx < primes.size() && (currentFactor * currentFactor <= N)) {
				if (N % currentFactor == 0) {
					factorCount++;
					while (N % currentFactor == 0) {
						N /= currentFactor;
					}
				}
				idx++;
				if (idx < primes.size()) {
					currentFactor = primes.get(idx);
				}
			}
			if (N != 1) {
				factorCount++;
			}
			System.out.println(factorCount);
		}
		in.close();
	}

	static void sieve(int N) {
		boolean[] prime = new boolean[N + 1];
		Arrays.fill(prime, true);
		prime[0] = false;
		prime[1] = false;
		for (int p = 2; p * p <= N; p++) {
			if (prime[p]) {
				for (int i = p * p; i <= N; i += p) {
					prime[i] = false;
				}
			}
		}
		for (int p = 2; p <= N; p++) {
			if (prime[p]) {
				primes.add(p);
			}
		}
	}
}
