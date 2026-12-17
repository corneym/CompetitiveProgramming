import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * UVa Problem 01644</br>
 * Prime Gap</br>
 * Given a positive integer, which could be prime, calculate gap between next
 * prime lower and next prime higher or 0 if inout is prime.</bif r> Initial
 * thoughts - list primes using Sieve of Eratosthenes into array/list, then
 * binary search for location and find gap.</br>
 * AC</br>
 * Notes: Sieve is O(N log(log N)). Apparently can be implemented in O(N). There
 * is a new Sieve on the market :-) - The Sieve of Atkin, which is O(N) and can
 * be made faster O(N/log(log N)) !!
 * 
 * @author - Malcolm Corney
 * @version 0.1 - 06/11/2024
 */
public class P01644 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);

		// sieve
		int MAX = 1299750;
//		int MAX = 100;
		ArrayList<Integer> primes = new ArrayList<Integer>();
		boolean[] prime = new boolean[MAX];
		Arrays.fill(prime, true);
		prime[0] = false;
		prime[1] = false;

		for (int candidate = 2; candidate < MAX; candidate++) {
			if (prime[candidate]) {
				for (long j = (long) candidate * candidate; j < MAX; j += candidate) {
					prime[(int) j] = false;
				}
				primes.add(candidate);
			}
		}

		int N = Integer.parseInt(in.readLine());
		int low = 0;
		int high = primes.size() - 1;
		while (N != 0) {

			int index = binarySearch(primes, N, low, high);
			int gap = 0;
			if (index < 0) {
				index = -index;
				gap = primes.get(index + 1) - primes.get(index);
			}

			out.println(gap);
			N = Integer.parseInt(in.readLine());
		}

		out.close();
		in.close();
	}

	static int binarySearch(ArrayList<Integer> primes, int key, int left, int right) {
		int mid;
		while (left <= right) {
			mid = (left + right) / 2;
			if (primes.get(mid) == key) {
				return mid;
			} else if (primes.get(mid) < key) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return -right;
	}

}
