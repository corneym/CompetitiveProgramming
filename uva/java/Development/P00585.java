import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 585</br>
 * Triangles</br>
 * Find largest triangle up or down from a point.
 */
public class P00585 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(in.readLine());
		int T = 1;
		while (N != 0) {
			int gridWidth = 2 * N - 1;
			// read data
			boolean[][] grid = new boolean[N][gridWidth];
			for (int row = 0; row < N; row++) {
				String pattern = in.readLine().trim();
				for (int col = row, i = 0; col < gridWidth - row; col++, i++) {
					if (pattern.charAt(i) == '-') {
						grid[row][col] = true;
					}
				}
			}

			int maxCount = 0;
			for (int row = 0; row < N; row++) {
				for (int col = row; col < gridWidth - row; col++) {
					if (grid[row][col]) {
						// check next row has one on either side and so on
						int nextRow = row + 1;
						int width = 1;
						int count = 1;
						boolean nextRowOK = true;
						while (nextRowOK && nextRow < N) {
							int minCol = col - width;
							int maxCol = col + width;
							if (minCol >= 0 && maxCol <= gridWidth) {
								for (int i = minCol; nextRowOK && i <= maxCol; i++) {
									nextRowOK = nextRowOK && grid[nextRow][i];
								}
							} else {
								nextRowOK = false;
							}
							if (nextRowOK) {
								count += 2 * width + 1;
								nextRow++;
								width++;
							}
						}
						if (count > maxCount) {
							maxCount = count;
							System.out.printf("down %d.%d = %d%n", row, col, count);
						}
					}
				}
			}
			for (int row = N - 1; row >= 0; row--) {
				for (int col = row; col < gridWidth - row; col++) {
					if (grid[row][col]) {
						// check next row has one on either side and so on
						int nextRow = row - 1;
						int width = 1;
						int count = 1;
						boolean nextRowOK = true;
						while (nextRowOK && nextRow >= 0) {
							int minCol = col - width;
							int maxCol = col + width;
							if (minCol >= 0 && maxCol <= gridWidth) {
								for (int i = minCol; nextRowOK && i <= maxCol; i++) {
									nextRowOK = nextRowOK && grid[nextRow][i];
								}
							} else {
								nextRowOK = false;
							}
							if (nextRowOK) {
								count += 2 * width + 1;
								nextRow--;
								width++;
							}
						}
						if (count > maxCount) {
							maxCount = count;
							System.out.printf("up %d.%d = %d%n", row, col, count);
						}
					}
				}
			}
			System.out.printf("Triangle #%d%nThe largest triangle area is %d.%n%n", T, maxCount);

			// get next
			N = Integer.parseInt(in.readLine());
			T++;
		}
		in.close();
	}

}
