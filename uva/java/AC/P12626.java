import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12626</br>
 * I heart Pizza</br>
 * Count instances of letters in input string. Find maximum minimum of letters
 * based on frequency in MARGARITA.
 */
public class P12626 {
	// public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			String line = in.readLine();
			int[] counts = new int[26];
			for (int i = 0; i < line.length(); i++) {
				counts[line.charAt(i) - 'A']++;
			}
			int pizzas = Integer.MAX_VALUE;
			pizzas = Math.min(pizzas, counts['A' - 'A'] / 3);
			pizzas = Math.min(pizzas, counts['G' - 'A']);
			pizzas = Math.min(pizzas, counts['I' - 'A']);
			pizzas = Math.min(pizzas, counts['M' - 'A']);
			pizzas = Math.min(pizzas, counts['R' - 'A'] / 2);
			pizzas = Math.min(pizzas, counts['T' - 'A']);
			System.out.println(pizzas);
		}
		in.close();
	}

}
