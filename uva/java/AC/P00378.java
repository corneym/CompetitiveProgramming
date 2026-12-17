import java.util.Objects;
import java.util.Scanner;

/**
 * UVa Problem 378</br>
 * Intersecting Lines</br>
 * Read in N sets of four (x,y) points. The first two describe one line, the
 * second two describe another line. Output is absed on whether the lines are
 * collinear (SAME), parallel (NONE) or intersecting (the point of
 * intersection). Sample data was sufficient for shaking out the bugs in the
 * Line class.
 */
public class P00378 {
//public class Main {

	public static void main(String[] args) {
		new P00378().run();
//		new Main().run();

	}

	private void run() {
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		System.out.println("INTERSECTING LINES OUTPUT");
		for (int i = 0; i < N; i++) {
			Line line1 = new Line(new Point(in.nextInt(), in.nextInt()), new Point(in.nextInt(), in.nextInt()));
			Line line2 = new Line(new Point(in.nextInt(), in.nextInt()), new Point(in.nextInt(), in.nextInt()));
			if (line1.areSame(line2)) {
				System.out.println("LINE");
			} else if (line1.areParallel(line2)) {
				System.out.println("NONE");
			} else if (line1.intersectsWith(line2)) {
				Point intersection = line1.intersection(line2);
				System.out.printf("POINT %s%n", intersection);
			}
		}
		System.out.println("END OF OUTPUT");
		in.close();
	}

	class Point implements Comparable<Point> {
		private double x;
		private double y;

		public Point() {

		}

		public Point(double x, double y) {
			this.x = x;
			this.y = y;
		}

		/**
		 * @return the x
		 */
		public double getX() {
			return x;
		}

		/**
		 * @return the y
		 */
		public double getY() {
			return y;
		}

		public void setX(double x) {
			this.x = x;
		}

		public void setY(double y) {
			this.y = y;
		}

		@Override
		public boolean equals(Object o) {
			Point other = (Point) o;
			return x == other.x && y == other.y;
		}

		@Override
		public int hashCode() {
			return Objects.hash(x, y);
		}

		@Override
		public int compareTo(Point other) {
			double diff = x - other.x;
			if (diff == 0) {
				diff = y - other.y;
			}
			if (diff < 0.0)
				return -1;
			else if (diff > 0.0)
				return 1;
			else
				return 0;
		}

		@Override
		public String toString() {
			return (String.format("%.2f %.2f", x, y));
		}
	}

	class Line {

		private static final double EPS = 1e-09;

		private double a;
		private double b;
		private double c;

		public Line(Point p1, Point p2) {

			// gradient = infinity if x values are the same
			if (p1.getX() == p2.getX()) {
				a = 1.0;
				b = 0.0;
				c = -p1.getX();
			} else {
				a = -(p1.getY() - p2.getY()) / ((p1.getX() - p2.getX()));
				b = 1.0;
				c = -(a * p1.getX()) - (b * p1.getY());
			}
		}

		/**
		 * Parallel lines will have the same value for a and b.
		 * 
		 * @param other
		 * @return
		 */
		public boolean areParallel(Line other) {
			return (Math.abs(a - other.a) < EPS && Math.abs(b - other.b) < EPS);
		}

		public boolean areSame(Line other) {
			return areParallel(other) && (Math.abs(c - other.c) < EPS);
		}

		public boolean intersectsWith(Line other) {
			return !areSame(other) && !areParallel(other);
		}

		public Point intersection(Line other) {
			Point intersection = new Point();
			intersection.setX((other.b * c - b * other.c) / (other.a * b - a * other.b));
			if (Math.abs(b) > EPS) {
				intersection.setY(-(a * intersection.getX() + c) / b);
			} else {
				intersection.setY(-(other.a * intersection.getX() + other.c) / other.b);
			}
			return intersection;
		}

		@Override
		public String toString() {
			return String.format("%.3fx + %.3fy + %.3f", a, b, c);
		}
	}
}
