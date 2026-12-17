import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * UVa Problem 00884</br>
 * Factorial Factors</br>
 * Generate primes up to 1000000. Factorise each value between 2 and N to count
 * the prime factors. Store.</br>
 * TLE</br>
 * Only care about prime factors less than 1000 due to 1000^2 = 1000000 being
 * the maximum input value. Each input value between 2 and MAX is count of
 * number of factors for the current value plus total of factors for previous
 * value. Store running sum in array. Calculating all was still TLE (could have
 * been from using iterator. HighTide marker implemented in case max value was
 * not required. High tide marker was not necessary. Use indexing into array
 * list rather than using an iterator. Also, must use PrintWriter for output
 * stream.
 * 
 * @author Malcolm Corney
 * @version 0.1 - 06/11/2024
 * 
 */
public class P00884 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		String line;

		// sieve
		int MAX = 1000001;
		ArrayList<Integer> primes = new ArrayList<Integer>();
		boolean[] prime = new boolean[1001];
		Arrays.fill(prime, true);
		prime[0] = false;
		prime[1] = false;
		for (int candidate = 2; candidate < 1001; candidate++) {
			if (prime[candidate]) {
				for (long j = (long) candidate * candidate; j < 1001; j += candidate) {
					prime[(int) j] = false;
				}
				primes.add(candidate);
			}
		}

		// count and sum prime factors
		int[] factors = new int[MAX];
		int max = primes.size();
		for (int i = 2; i < MAX; i++) {
			int val = i;
			int count = 0;
			for (int j = 0; j < max; j++) {
				int candidate = primes.get(j);
				while (val % candidate == 0) {
					count++;
					val = val / candidate;
				}
			}
			if (val > 1) {
				count++;
			}
			factors[i] = count + factors[i - 1];
		}

		while ((line = in.readLine()) != null) {
			int N = Integer.parseInt(line);
			out.println(factors[N]);
		}
		in.close();
		out.close();
	}
}
