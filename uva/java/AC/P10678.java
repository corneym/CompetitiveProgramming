import java.util.Scanner;

/**
 * UVa Problem 10678</br>
 * The Grazing Cow</br>
 * Two posts, d units apart provide anchors for a rope l units in length. If
 * stretched, what area would the rope cover with a tour around the limits of
 * the rope. The shape traced is an ellipse. Area of an ellipse A = pi * (centre
 * to vertical edge) * (centre to horizontal edge.
 */
public class P10678 {
//public class Main {

	public static void main(String[] args) {
		new P10678().run();
//		new Main().run();
	}

	private void run() {
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		for (int i = 0; i < N; i++) {
			double D = in.nextInt();
			double L = in.nextInt();
			double area = Math.PI * Math.sqrt(L * L / 4.0 - D * D / 4.0) * L / 2.0;
			System.out.printf("%.3f%n", area);
		}
		in.close();
	}

}
