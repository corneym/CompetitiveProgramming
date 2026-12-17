import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 12043</br>
 * Divisors</br>
 * Find prime factors? Or simply go from 1 to root(N) and test, count pairs when
 * it is not a perfect square. Do this for all in the series between start and
 * end divisible by the step. Time saver - memoize partial results for the d and
 * sigma functions as defined in the problem spec.</br>
 * AC</br>
 * 
 * @author Malcolm Corney
 * @version 0.1 - 06/11/2024
 * 
 */
public class P12043 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int start, end, step, quotient, remainder, g, count;
		long sum, h;
		int T = Integer.parseInt(in.readLine());
		int[] d = new int[100001];
		long[] sigma = new long[100001];
		for (int t = 0; t < T; t++) {
			String[] tokens = in.readLine().split(" ");
			start = Integer.parseInt(tokens[0]);
			end = Integer.parseInt(tokens[1]);
			step = Integer.parseInt(tokens[2]);
			quotient = start / step;
			remainder = start % step;
			if (remainder != 0) {
				start = (quotient + 1) * step;
			}

			g = 0;
			h = 0;
			for (int val = start; val <= end; val += step) {
				if (d[val] == 0) {
					count = 0;
					sum = 0;
					for (long factor = 1; factor * factor <= val; factor++) {
						if (val % factor == 0) {
							if (val == factor * factor) {
								count++;
								sum += factor;
							} else {
								count += 2;
								sum += factor + val / factor;
							}
						}
					}
					d[val] = count;
					sigma[val] = sum;
				}
				g += d[val];
				h += sigma[val];
			}
			out.print(g);
			out.print(' ');
			out.println(h);
		}
		in.close();
		out.close();
	}
}
