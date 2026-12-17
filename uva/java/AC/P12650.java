import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12650</br>
 * Dangerous Dive</br>
 * Work out which values are left in a set of values. This implementation is
 * O(N). Should be quick enough to avoid TLE? Yes. AC.
 */
public class P12650 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			int V = Integer.parseInt(tokens[0]);
			int R = Integer.parseInt(tokens[1]);
			if (R == V) { // small optimisation
				System.out.println("*");
				in.readLine();
			} else {
				boolean[] returned = new boolean[V + 1];
				tokens = in.readLine().split(" ");
				for (int i = 0; i < R; i++) {
					returned[Integer.parseInt(tokens[i])] = true;
				}
				for (int i = 1; i <= V; i++) {
					if (!returned[i]) {
						System.out.printf("%d ", i);
					}
				}
				System.out.println();
			}
		}
		in.close();
	}
}
