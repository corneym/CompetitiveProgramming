import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P00948</br>
 * Fibonaccimal Base</br>
 * Use Fibonacci Numbers as a base for numbers. 1 indicates Fibonacci Number is
 * one of those that adds up to the total. This looks like a greedy algorithm.
 * Subtract the largest Fib number from the given number. </br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 12/12/2024
 */
public class P00948 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);

		int[] fibs = new int[38];
		fibs[0] = 1;
		fibs[1] = 2;
		for (int i = 2; i < 38; i++) {
			fibs[i] = fibs[i - 1] + fibs[i - 2];
		}

		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			int N = Integer.parseInt(in.readLine());
			int index = 37;
			out.printf("%d = ", N);
			boolean firstOutput = false;
			while (N >= 0 && index >= 0) {
				if (fibs[index] <= N) {
					out.print(1);
					N -= fibs[index];
					firstOutput = true;
				} else {
					if (firstOutput) {
						out.print(0);
					}
				}
				index--;
			}
			out.println(" (fib)");
		}

		in.close();
		out.close();
	}
}
