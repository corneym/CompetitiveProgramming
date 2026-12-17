import java.util.Scanner;

/**
 * UVa Problem 10286</br>
 * Trouble with a Pentagon</br>
 * Fit the largest square inside a pentagon of given edge length. Calculate edge
 * length of square. Interior angle of pentagon is 108 degrees.
 */
public class P10286 {
//public class Main {

	public static void main(String[] args) {
		new P10286().run();
//		new Main().run();
	}

	private void run() {
		Scanner in = new Scanner(System.in);
		while (in.hasNextDouble()) {
			double hyp = in.nextDouble();
			double x1 = -Math.sin(Math.toRadians(54));
			double y1 = -Math.cos(Math.toRadians(54));
			Point p1 = new Point(x1, y1);
			double x2 = Math.cos(Math.toRadians(72)) + x1;
			double y2 = -Math.sin(Math.toRadians(72)) + y1;
			Point p2 = new Point(x2, y2);
			Point origin = new Point(0, 0);
			Point square = new Point(-1, -1);
			Line line1 = new Line(p1, p2);
			Line line2 = new Line(origin, square);
			Point intersection = line1.intersection(line2);
			double length = origin.distance(intersection);
			System.out.printf("%.10f%n", length * hyp);
		}
		in.close();
	}

	class Point {
		static final double EPS = 1e-9;

		public double x;
		public double y;

		public Point() {

		}

		public double distance(Point other) {
			return Math.sqrt((x - other.x) * (x - other.x) + (y - other.y) * (y - other.y));
		}

		public Point(double x, double y) {
			this.x = x;
			this.y = y;
		}

		@Override
		public String toString() {
			return (String.format("(%.1f, %.1f)", x, y));
		}
	}

	class Line {

		private static final double EPS = 1e-09;

		private double a;
		private double b;
		private double c;

		public Line(Point p1, Point p2) {

			// gradient = infinity if x values are the same
			if (p1.x == p2.x) {
				a = 1.0;
				b = 0.0;
				c = -p1.x;
			} else {
				a = -((p1.y - p2.y) / (p1.x - p2.x));
				b = 1.0;
				c = -(a * p1.x) - (b * p1.y);
			}
		}

		public Point intersection(Line other) {
			Point intersection = new Point();
			intersection.x = ((other.b * c - b * other.c) / (other.a * b - a * other.b));
			if (Math.abs(b) > EPS) {
				intersection.y = (-(a * intersection.x + c) / b);
			} else {
				intersection.y = (-(other.a * intersection.x + other.c) / other.b);
			}
			return intersection;
		}
	}
}
