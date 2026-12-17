
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P10200</br>
 * Prime Time</br>
 * Pregenerate values according to formula n^2 + n + 41. Check if prime.
 * Increment a cumulative count of primes as the values are generated.</br>
 * AC. After storing values in i+1 position.
 * 
 * 
 * @author Malcolm Corney
 * @version 0.1 - 15/11/2024
 */
public class P10200 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P10200().run();
//		new Main().run();
	}

	int MAX = 10002;
	int[] cumulativeCount = new int[MAX];

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);

		cumulativeCount[0] = 0;
		for (int i = 0; i <= 10000; i++) {
			cumulativeCount[i + 1] = cumulativeCount[i];
			if (isPrime(i * i + i + 41)) {
				cumulativeCount[i + 1]++;
			}
		}

		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			int start = Integer.parseInt(tokens[0]);
			int end = Integer.parseInt(tokens[1]);
			int denominator = end - start + 1;
			int numerator = cumulativeCount[end + 1] - cumulativeCount[start];
			out.printf("%.2f%n", 100.0 * numerator / denominator + 1e-6);
		}
		in.close();
		out.close();
	}

	boolean isPrime(long value) {
		if (value % 2 == 0) {
			return false;
		}
		for (int i = 3; i * i <= value; i += 2) {
			if (value % i == 0) {
				return false;
			}
		}
		return true;
	}
}
