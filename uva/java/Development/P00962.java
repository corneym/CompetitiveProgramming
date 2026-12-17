
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.TreeSet;

/**
 * UVa Problem P00962</br>
 * Taxicab Numbers</br>
 * Taxicab numbers are those that can be expressed as the sum of two cubes in
 * more than one way.</br>
 * Output the taxicab numbers between a low and high value. Precalculate the
 * taxicab numbers. There are only 1000 odd. Walk the list to output the
 * values.</br>
 * AC on first attempt.
 * 
 * @author Malcolm Corney
 * @version 0.1 -
 */
public class P00962 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P00962().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		HashSet<Long> sums = new HashSet<Long>();
		TreeSet<Long> cabNumbers = new TreeSet<Long>();
		for (int i = 1; i <= 1001; i++) {
			for (int j = i; j <= 1001; j++) {
				long sum = i * i * i + j * j * j;
				if (sum <= 1000100000L) {
					if (sums.contains(sum)) {
						cabNumbers.add(sum);
					}
					sums.add(sum);
				}
			}
		}
		String line;
		while ((line = in.readLine()) != null) {
			int low = Integer.parseInt(line);
			int high = low + Integer.parseInt(in.readLine());
			int count = 0;
			for (Long l : cabNumbers) {
				if (l >= low && l <= high) {
					count++;
					out.println(l);
					if (l > high) {
						break;
					}
				}
			}
			if (count == 0) {
				out.println("None");
			}
		}

		in.close();
		out.close();
	}
}
