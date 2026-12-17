import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * UVa Problem 184</br>
 * Laser Lines</br>
 * Given a set of 2D-points, work out which points are on the same line. Output
 * the points in increasing x, then y order.
 */
public class P00184 {
//public class Main {

	public static void main(String[] args) {
		new P00184().run();
//		new Main().run();
	}

	private void run() {
		Scanner in = new Scanner(System.in);
		int x = in.nextInt();
		int y = in.nextInt();
		int N = 0;

		while (!(x == 0 && y == 0)) {
			Point[] points = new Point[300];

			while (!(x == 0 && y == 0)) {
				Point p = new Point(x, y);
				points[N++] = p;
				x = in.nextInt();
				y = in.nextInt();
			}
			if (N == 0) {
				break;
			}
			TreeMap<Line, TreeSet<Point>> map = new TreeMap<Line, TreeSet<Point>>();
			for (int i = 0; i < N - 1; i++) {
				for (int j = i + 1; j < N; j++) {
					Line line = new Line(points[i], points[j]);
					TreeSet<Point> set = map.get(line);
					if (set == null) {
						set = new TreeSet<Point>();
						map.put(line, set);
					}
					set.add(points[i]);
					set.add(points[j]);
				}
			}

			ArrayList<String> output = new ArrayList<String>();
			for (TreeSet<Point> set : map.values()) {
				if (set.size() > 2) {

					// This is ugly. It would be much nicer if the lines were output in some more
					// natural manner.
					String str = "";
					for (Point p : set) {
						str += p;
					}
					output.add(str);
				}
			}
			if (output.size() > 0) {

				// continued ugliness
				Collections.sort(output);
				System.out.println("The following lines were found:");
				for (String s : output) {
					System.out.println(s);
				}
			} else {
				System.out.println("No lines were found");
			}
			x = in.nextInt();
			y = in.nextInt();
			N = 0;
		}
		in.close();
	}

	private class Point implements Comparable<Point> {

		private int X;
		private int Y;
		private double x;
		private double y;

		public Point() {

		}

		public Point(int x, int y) {
			X = x;
			this.x = x;
			Y = y;
			this.y = y;
		}

		/**
		 * @return the x
		 */
		public int getX() {
			return X;
		}

		/**
		 * @return the y
		 */
		public int getY() {
			return Y;
		}

		public void setX(double x) {
			this.x = x;
		}

		public void setY(double y) {
			this.y = y;
		}

		@SuppressWarnings("unused")
		public boolean equals(Point other) {
			return x == other.x && y == other.y;
		}

		@Override
		public int compareTo(Point other) {
			double diff = x - other.x;
			if (diff == 0) {
				diff = y - other.y;
			}
			return diff > 0 ? 1 : diff < 0 ? -1 : 0;
		}

		@Override
		public String toString() {
			return (String.format("(%4d,%4d)", X, Y));
		}
	}

	private class Line implements Comparable<Line> {

		private double EPS = 1e-09;

		private double a;
		private double b;
		private double c;

		public Line(Point p1, Point p2) {

			// gradient = infinity if x values are the same
			if (p1.getX() == p2.getX()) {
				a = 1.0;
				b = 0.0;
				c = -(double) p1.getX();
			} else {
				a = -((double) p1.getY() - (double) p2.getY()) / (((double) p1.getX() - (double) p2.getX()));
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

		@SuppressWarnings("unused")
		public boolean intersectsWith(Line other) {
			return !areSame(other) && !areParallel(other);
		}

		@SuppressWarnings("unused")
		public Point intersection(Line other) {
			Point intersection = new Point();
			intersection.setX((other.b * c - b * other.c) / (other.a * b - a * other.b));
			if (Math.abs(b) > EPS) {
				intersection.setY(-(a * intersection.getX() + c) / b);
			} else {
				intersection.setY(-(other.a * intersection.getX()) / other.b);
			}
			return intersection;
		}

		@Override
		public String toString() {
			return String.format("%.3fx + %.3fy + %.3f", a, b, c);
		}

		@Override
		public int compareTo(Line other) {
			double diff = a - other.a;
			if (diff == 0) {
				diff = b - other.b;
				if (diff == 0) {
					diff = c - other.c;
				}
			}
			return diff > 0 ? -1 : diff < 0 ? 1 : 0;
		}

	}

}
