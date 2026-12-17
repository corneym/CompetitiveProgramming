import java.util.Scanner;

/**
 * UVa 10074</br>
 * Take the Land</br>
 */
public class P10074 {
//public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		while (true) {
			int R = in.nextInt();
			int C = in.nextInt();
			if (R == 0 && C == 0) {
				break;
			}

			// read input
			int[][] sum = new int[R + 1][C + 1];
			for (int r = 1; r <= R; r++) {
				for (int c = 1; c <= C; c++) {
					sum[r][c] = in.nextInt() == 1 ? 0 : 1;
					sum[r][c] = sum[r][c - 1] + sum[r - 1][c] - sum[r - 1][c - 1] + sum[r][c];
				}
			}

			// process matrix
			int maxArea = 0;
			for (int i = 1; i <= R; i++) {
				for (int j = 1; j <= C; j++) {
					for (int r = i; r <= R; r++) {
						for (int c = 1; c <= C; c++) {
							int area = (r - i + 1) * (c - j + 1);
							if (area >= maxArea) {
								int free = sum[r][c] - sum[i - 1][c] - sum[r][j - 1] + sum[i - 1][j - 1];
								if (free == area) {
									maxArea = max(maxArea, area);
								}
							}
						}
					}
				}
			}

			// output
			System.out.println(maxArea);
		}
		in.close();
	}

	static int max(int a, int b) {
		return a > b ? a : b;
	}
}
