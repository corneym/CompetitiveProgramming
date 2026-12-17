import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 585</br>
 * Triangles</br>
 * Find largest triangle up or down from a point.
 */
public class P00585 {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(in.readLine());
		while (N != 0) {

			// read data
			boolean[][] grid = new boolean[N][2 * N - 1];
			for (int row = 0; row < N; row++) {
				String pattern = in.readLine().trim();
				for (int col = row, i = 0; col < 2 * N - 1 - row; col++, i++) {
					if (pattern.charAt(i) == '-') {
						grid[row][col] = true;
					}
				}
			}

			int maxCount = 0;
			for (int row = 0; row < N; row++) {
				for (int col = 0; col < 2 * N - 1; col++) {
					if (grid[row][col]) {
						// check next row has one on either side and so on
						int nextRow = row + 1;
						int width = 1;
						int count = 1;
						boolean nextRowOK = true;
						while (nextRowOK && nextRow < N) {
							for (int i = col - width; i <= col + width; i++) {
								if (i > 0 && i < N) {
									nextRowOK = nextRowOK && grid[nextRow][i];
								}
							}
							if (nextRowOK) {
								count += width * 2 + 1;
								nextRow++;
								width++;
							}
						}
						if (count > maxCount) {
							maxCount = count;
						}
					}
				}
			}
			System.out.println(maxCount);

			// get next
			N = Integer.parseInt(in.readLine());
		}
		in.close();
	}

}
