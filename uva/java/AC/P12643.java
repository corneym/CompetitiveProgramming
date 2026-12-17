import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12643</br>
 * Tennis Rounds</br>
 * Which round will two seeded players meet?</br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 29/9/2024
 */
public class P12643 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			int i = Integer.parseInt(tokens[1]);
			int j = Integer.parseInt(tokens[2]);
			int diff = Math.abs(i - j);
			int round = 0;
			while (diff > 0) {
				i = (i + 1) / 2;
				j = (j + 1) / 2;
				diff = Math.abs(i - j);
				round++;
			}
			System.out.println(round);
		}
		in.close();
	}
}
