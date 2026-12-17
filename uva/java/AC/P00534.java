import java.util.Scanner;

/**
 * Frogger</br>
 * UVa 534</br>
 * 
 * @author Malcolm. Created 11/06/2013.
 */
//public class Main {
public class P00534 {

	public static void main(String[] args) {
//		new Main().run();
		new P00534().run();
	}

	static int INF = 999999;

	void run() {
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		int t = 1;
		while (N != 0) {
			Point[] points = new Point[N];
			for (int i = 0; i < N; i++) {
				points[i] = new Point(in.nextInt(), in.nextInt());
			}
			double[][] d = new double[N][N];
			for (int i = 0; i < N - 1; i++) {
				for (int j = i + 1; j < N; j++) {
					d[i][j] = points[i].distance(points[j]);
					d[j][i] = d[i][j];
				}
				d[i][i] = 0;
			}

			for (int k = 0; k < N; k++) {
				for (int i = 0; i < N; i++) {
					for (int j = 0; j < N; j++) {
						d[i][j] = Math.min(d[i][j], Math.max(d[i][k], d[k][j]));
					}
				}
			}

			System.out.printf("Scenario #%d%nFrog Distance = %.3f%n%n", t++, d[0][1]);
			N = in.nextInt();
		}
		in.close();
	}

	class Point {
		int x;
		int y;

		Point(int a, int b) {
			x = a;
			y = b;
		}

		double distance(Point other) {
			double dx = x - other.x;
			double dy = y - other.y;
			return Math.sqrt(dx * dx + dy * dy);
		}
	}
}
