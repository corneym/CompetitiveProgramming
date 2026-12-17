import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 10491</br>
 * Cows and Cars</br>
 * A generalisation of the Monty Hall problem with the proviso that you always
 * switch doors. Need to count wins if you pick a cow and if you pick a car and
 * then count the number of possible outcomes.</br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 7/11/2024
 */
public class P10491 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.trim().split(" ");
			int cows = Integer.parseInt(tokens[0]);
			int cars = Integer.parseInt(tokens[1]);
			int open = Integer.parseInt(tokens[2]);
			int wins = cars * cows + (cars - 1) * cars;
			int trials = (cars + cows) * (cars + cows - open - 1);
			double probability = (double) wins / (double) trials;
			out.printf("%.5f%n", probability);
		}
		in.close();
		out.close();
	}
}
