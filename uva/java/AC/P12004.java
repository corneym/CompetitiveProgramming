import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 12004</br>
 * Bubble Sort</br>
 * Analysis of cases shows answer is (sum 0 to n-1)/2. </br>
 * Must take care with overflow of N^2.</br>
 * AC !!
 * 
 * @author Malcolm Corney
 * @version 0.1 8/11/2024
 */
public class P12004 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			long N = Long.parseLong(in.readLine());
			long swaps = N * (N - 1) / 2;
			if (swaps % 2 == 0) {
				out.printf("Case %d: %d%n", t, swaps / 2);
			} else {
				out.printf("Case %d: %d/2%n", t, swaps);
			}
		}
		in.close();
		out.close();
	}
}
