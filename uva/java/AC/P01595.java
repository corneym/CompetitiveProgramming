import java.util.Arrays;
import java.util.Scanner;

/**
 * UVa Problem P01595</br>
 * Symmetry</br>
 * For a given set of points determine if there is a line of symmetry between
 * the left half and the right half of the points if they are listed in x- then
 * y- order.
 */
public class P01595 {
//public class Main {

	public static void main(String[] args) {
		new P01595().run();
//		new Main().run();
	}

	Point[] points;

	private void run() {
		Scanner in = new Scanner(System.in);
		int T = in.nextInt();
		for (int t = 0; t < T; t++) {
			int N = in.nextInt();
			points = new Point[N];
			boolean symmetric = true;
			for (int n = 0; n < N; n++) {
				points[n] = new Point(in.nextInt(), in.nextInt());
			}
			Arrays.sort(points);
			double middle = (points[0].x + points[N - 1].x) / 2.0;
			int i = 0;
			while (symmetric && points[i].x < middle) {
				Point left = points[i];
				Point right = new Point(middle + (middle - left.x), left.y);
				i++;
				if (!find(right)) {
					symmetric = false;
				}
			}
			while (symmetric && i < N / 2) {
				if (middle != points[i].x || middle != points[N - i - 1].x) {
					symmetric = false;
				}
				i++;
			}
			System.out.printf("%s%n", symmetric ? "YES" : "NO");
		}
		in.close();
	}

	private boolean find(Point key) {
		int low = 0;
		int hi = points.length - 1;
		int mid = (low + hi) / 2;
		while (low <= hi) {
			if (key.equals(points[mid])) {
				return true;
			} else if (key.lessThan(points[mid])) {
				hi = mid - 1;
			} else {
				low = mid + 1;
			}
			mid = (low + hi) / 2;
		}
		return false;

	}

	class Point implements Comparable<Point> {
		public double x;
		public double y;

		public Point(double x, double y) {
			this.x = x;
			this.y = y;
		}

		@Override
		public boolean equals(Object o) {
			Point other = (Point) o;
			return x == other.x && y == other.y;
		}

		@Override
		public int compareTo(Point other) {
			double diff = x - other.x;
			if (diff == 0) {
				diff = y - other.y;
			}
			return diff < 0 ? -1 : diff > 0 ? 1 : 0;
		}

		public boolean lessThan(Point other) {
			return compareTo(other) == -1;
		}

		@Override
		public String toString() {
			return String.format("(%.3f,%.3f)", x, y);
		}
	}
}
