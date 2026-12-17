import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

/**
 * UVa Problem 12150</br>
 * Pole Position</br>
 * Read cars in current race order - car number followed by places gained. Add
 * places gained to current position. Output order of cars at start if order is
 * valid - no duplicates in position and positions are 1 to n.
 */
public class P12150 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P12150().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(in.readLine());
		while (N != 0) {
			Car[] cars = new Car[N];
			for (int pos = 0; pos < N; pos++) {
				String[] tokens = in.readLine().split(" ");
				Car car = new Car(pos, Integer.parseInt(tokens[0]), Integer.parseInt(tokens[1]));
				cars[pos] = car;
			}
			Arrays.sort(cars);
			boolean ok = true;
			for (int i = 0; ok && i < N; i++) {
				ok = cars[i].pos == i;
			}
			if (ok) {
				for (int i = 0; i < N; i++) {
					if (i > 0) {
						System.out.print(" ");
					}
					System.out.print(cars[i].id);
				}
				System.out.println();
			} else {
				System.out.println(-1);
			}
			N = Integer.parseInt(in.readLine());
		}
		in.close();
	}

	class Car implements Comparable<Car> {
		int id;
		int pos;

		Car(int pos, int id, int gain) {
			this.id = id;
			this.pos = pos + gain;
		}

		@Override
		public int compareTo(Car o) {
			return pos - o.pos;
		}
	}

}
