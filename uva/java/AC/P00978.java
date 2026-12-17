import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.Vector;

/**
 * UVa Problem 978</br>
 * Lemmings Battle!</br>
 * Place each team into a priority queue. Select max value for each of B
 * battles. Return any winner to the PQ.
 */
public class P00978 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P00978().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			String[] tokens = in.readLine().split(" ");
			int B = Integer.parseInt(tokens[0]);
			int nGreen = Integer.parseInt(tokens[1]);
			int nBlue = Integer.parseInt(tokens[2]);
			PriorityQueue<Lemming> pqGreen = new PriorityQueue<Lemming>();
			PriorityQueue<Lemming> pqBlue = new PriorityQueue<Lemming>();
			for (int i = 0; i < nGreen; i++) {
				pqGreen.add(new Lemming(Integer.parseInt(in.readLine())));
			}
			for (int i = 0; i < nBlue; i++) {
				pqBlue.add(new Lemming(Integer.parseInt(in.readLine())));
			}
			while (pqGreen.size() > 0 && pqBlue.size() > 0) {
				int battles = Math.min(B, Math.min(pqGreen.size(), pqBlue.size()));
				Vector<Lemming> greenVector = new Vector<Lemming>();
				Vector<Lemming> blueVector = new Vector<Lemming>();
				for (int b = 0; b < battles; b++) {
					int green = pqGreen.poll().value;
					int blue = pqBlue.poll().value;
					if (green < blue) {
						blueVector.add(new Lemming(blue - green));
					} else if (blue < green) {
						greenVector.add(new Lemming(green - blue));
					}
				}
				for (Lemming l : greenVector) {
					pqGreen.add(l);
				}
				for (Lemming l : blueVector) {
					pqBlue.add(l);
				}
			}
			if (pqGreen.isEmpty() && pqBlue.isEmpty()) {
				System.out.println("green and blue died");
			} else if (pqGreen.isEmpty()) {
				System.out.println("blue wins");
				while (!pqBlue.isEmpty()) {
					System.out.println(pqBlue.poll().value);
				}
			} else {
				System.out.println("green wins");
				while (!pqGreen.isEmpty()) {
					System.out.println(pqGreen.poll().value);
				}
			}
			if (t < T) {
				System.out.println();
			}
		}
		in.close();
	}

	class Lemming implements Comparable<Lemming> {

		int value;

		public Lemming(int n) {
			value = n;
		}

		@Override
		public int compareTo(Lemming other) {
			return other.value - value;
		}

		@Override
		public String toString() {
			return "" + value;
		}
	}
}
