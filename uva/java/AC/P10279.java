import java.util.Scanner;

/**
 * UVa 10279</br>
 * Mine Sweeper</br>
 * 
 * @author corneym - 28 May, 2014
 * 
 */
public class P10279 {
	// public class Main {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int T = in.nextInt();
		in.nextLine();
		for (int t = 0; t < T; t++) {
			in.nextLine();
			int N = in.nextInt();
			in.nextLine();
			char[][] grid = new char[N][N];
			int[][] counts = new int[N][N];
			char[][] touched = new char[N][N];
			boolean mineTouched = false;
			for (int i = 0; i < N; i++) {
				grid[i] = in.nextLine().toCharArray();
			}
			for (int i = 0; i < N; i++) {
				touched[i] = in.nextLine().toCharArray();
			}
			for (int r = 0; r < N; r++) {
				for (int c = 0; c < N; c++) {
					if (grid[r][c] == '*' && touched[r][c] == 'x') {
						mineTouched = true;
					}
					for (int dr = -1; dr <= 1; dr++) {
						for (int dc = -1; dc <= 1; dc++) {
							if (!(dr == 0 && dc == 0)) {
								if (r + dr >= 0 && r + dr < N && c + dc >= 0 && c + dc < N) {
									if (grid[r + dr][c + dc] == '*') {
										counts[r][c]++;
									}
								}
							}
						}
					}
				}
			}
			if (t > 0)
				System.out.println();
			for (int r = 0; r < N; r++) {
				for (int c = 0; c < N; c++) {
					if (mineTouched) {
						if (grid[r][c] == '*') {
							System.out.print('*');
						} else {
							if (touched[r][c] == 'x') {
								System.out.print(counts[r][c]);
							} else {
								System.out.print('.');
							}
						}
					} else {
						if (touched[r][c] == 'x') {
							System.out.print(counts[r][c]);
						} else {
							System.out.print('.');
						}
					}
				}
				System.out.println();
			}
		}
		in.close();
	}
}
