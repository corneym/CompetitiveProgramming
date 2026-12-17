import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * UVa Problem 01709</br>
 * Amalgamated Artichokes</br>
 * Generate a series of numbers from a given function for k times. Find the
 * maximum delta between a local maximum and all the minima after it. Input
 * values go into a trigonometric function calculation. Input values are in
 * radians.
 */
public class P01709 {
//public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			int p = Integer.parseInt(tokens[0]);
			int a = Integer.parseInt(tokens[1]);
			int b = Integer.parseInt(tokens[2]);
			int c = Integer.parseInt(tokens[3]);
			int d = Integer.parseInt(tokens[4]);
			int N = Integer.parseInt(tokens[5]);
			double maxDiff = 0;
			double max = p * (Math.sin(a + b) + Math.cos(c + d) + 2);
			for (int k = 2; k <= N; k++) {
				double current = p * (Math.sin(a * k + b) + Math.cos(c * k + d) + 2);
				if (max > current) {
					double diff = max - current;
					if (diff > maxDiff) {
						maxDiff = diff;
					}
				} else {
					max = current;
				}
			}

			System.out.printf("%.6f%n", maxDiff);
		}
		in.close();
	}
}
