import java.util.Scanner;

/**
 * UVa Problem 12996</br>
 * Ultimate Mango Challenge</br>
 * Read data. Ensure total does not exceed limit. Ensure each count does not
 * exceed limit for that type. Pretty straightforward. Preamble is pointless.
 */
public class P12996 {
//public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int T = in.nextInt();
		for (int t = 1; t <= T; t++) {
			int types = in.nextInt();
			int limit = in.nextInt();
			int[] counts = new int[types];
			int[] limits = new int[types];
			int total = 0;
			for (int i = 0; i < types; i++) {
				counts[i] = in.nextInt();
				total += counts[i];
			}
			boolean ok = true;
			for (int i = 0; i < types; i++) {
				limits[i] = in.nextInt();
				if (counts[i] > limits[i]) {
					ok = false;
				}
			}
			ok = ok && total <= limit;
			System.out.printf("Case %d: %s%n", t, ok ? "Yes" : "No");
		}
		in.close();
	}

}
