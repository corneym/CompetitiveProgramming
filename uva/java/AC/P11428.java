import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashMap;

/**
 * UVa Problem 11428</br>
 * Cubes</br>
 * Given x and y, find N where x^3 - y^3 = N. Prepopulate map with N --> (x,y).
 * Find smallest y if clash.</br>
 * AC on first attempt.
 *
 * @author Malcolm Corney
 * @version 0.1 - 11/11/2024
 */
public class P11428 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P11428().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		HashMap<Integer, Pair> map = new HashMap<Integer, Pair>();
		for (int x = 1; (long) x * x * x < Integer.MAX_VALUE; x++) {
			int xCubed = x * x * x;
			for (int y = 1; y * y * y < xCubed; y++) {
				int value = xCubed - y * y * y;
				if (value <= 10000) {
					// System.out.printf("%d %d %d %n", x, y, value);
					if (!map.containsKey(value)) {
						map.put(value, new Pair(x, y));
					} else {
						Pair pair = map.get(value);
						if (y < pair.y) {
							pair.x = x;
							pair.y = y;
						}
					}
				}
			}
		}
		int N = Integer.parseInt(in.readLine());
		while (N != 0) {
			if (map.containsKey(N)) {
				Pair p = map.get(N);
				out.printf("%d %d%n", p.x, p.y);
			} else {
				out.println("No solution");
			}
			N = Integer.parseInt(in.readLine());
		}

		in.close();
		out.close();
	}

	class Pair {
		int x;
		int y;

		Pair(int x, int y) {
			this.x = x;
			this.y = y;
		}
	}
}
