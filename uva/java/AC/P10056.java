import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 10056</br>
 * What is the Probability?</br>
 * P(1) first player wins is given probability + n * (1-given probability). Each
 * successive player is P(!1)*P(i) + ... Stop when value added gets < 1e-8?
 * Naive approach - brute force, track all players. Could be TLE. Nope! AC
 * 
 * @author Malcolm Corney
 * @version 0.1 7/11/2024
 */
public class P10056 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			String[] tokens = in.readLine().trim().split(" ");
			int players = Integer.parseInt(tokens[0]);
			double win = Double.parseDouble(tokens[1]);
			int winner = Integer.parseInt(tokens[2]) - 1;
			double[] probabilities = new double[players];
			int index = 0;
			double runningProbability = win;
			while (runningProbability > 1e-10) {
				probabilities[index] += runningProbability;
				runningProbability *= (1.0 - win);
				index = (index + 1) % players;
			}
			out.printf("%.4f%n", probabilities[winner]);
		}
		in.close();
		out.close();
	}
}
