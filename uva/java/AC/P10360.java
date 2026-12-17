import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 10360</br>
 * Rat Attack</br>
 * Update locations around the hit coordinate with radius d with number killed.
 * Then search for maximum. Can be done in one pass looking for maximum and
 * recording location. But there are 4 cases in Morass data that fail when
 * checking on the fly. UVa data has extra lines. Online judge does not.</br>
 * </p>
 * So this is brute force with careful addition of the values to the grid.
 */
public class P10360 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String[] tokens;
		int T = Integer.parseInt(in.readLine());
		while (T > 0) {
			int x = 0, y = 0, r, xmin, xmax, ymin, ymax, max = -1, minx = 2000, miny = 2000;
			int d = Integer.parseInt(in.readLine());
			int nests = Integer.parseInt(in.readLine());
			int[][] grid = new int[1025][1025];
			max = -1;
			for (int n = 0; n < nests; n++) {
				tokens = in.readLine().split(" ");
				x = Integer.parseInt(tokens[0]);
				y = Integer.parseInt(tokens[1]);
				r = Integer.parseInt(tokens[2]);
				xmin = x - d;
				xmax = x + d;
				ymin = y - d;
				ymax = y + d;
				for (int i = xmin; i <= xmax; i++) {
					if (i >= 0 && i <= 1024) {
						for (int j = ymin; j <= ymax; j++) {
							if (j >= 0 && j <= 1024) {
								grid[i][j] += r;
							}
						}
					}
				}
			}

			// now find the maximum killed and its min location.
			for (int i = 0; i < 1024; i++) {
				for (int j = 0; j < 1024; j++) {
					if (grid[i][j] > max) {
						minx = i;
						miny = j;
						max = grid[i][j];
					}
				}
			}
			System.out.printf("%d %d %d%n", minx, miny, max);
			T--;
		}
		in.close();
	}
}
