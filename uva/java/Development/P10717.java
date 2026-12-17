
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P10717</br>
 * Mint</br>
 * Calculate remainders and variance of table height. Needs more work based on
 * lcm or gcd of thicknesses
 * 
 * @author Malcolm Corney
 * @version 0.1 - 12/11/2024
 */
public class P10717 {

	public static void main(String[] args) throws Exception {
		new P10717().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		String line = in.readLine();
		int coinTypes, tables, small, big;
		while (!line.equals("0 0")) {
			String[] tokens = line.split(" ");
			coinTypes = Integer.parseInt(tokens[0]);
			tables = Integer.parseInt(tokens[1]);
			int[] coins = new int[coinTypes];
			for (int i = 0; i < coinTypes; i++) {
				coins[i] = Integer.parseInt(in.readLine());
			}
			for (int i = 0; i < tables; i++) {
				small = 0;
				big = Integer.MAX_VALUE;
				int height = Integer.parseInt(in.readLine());
				for (int j = 0; j < coinTypes; j++) {
					if (height % coins[j] > 0) {
						int q = height / coins[j];
						int under = q * coins[j];
						int over = under + coins[j];
						if (under > small) {
							small = under;
						}
						if (over < big) {
							big = over;
						}
					}
				}
				if (small == 0) {
					out.printf("%d %d%n", height, height);
				} else {
					out.printf("%d %d%n", small, big);
				}
			}

			line = in.readLine();
		}
		in.close();
		out.close();
	}
}
