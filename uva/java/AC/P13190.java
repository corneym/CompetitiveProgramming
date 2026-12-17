import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.PriorityQueue;

/**
 * UVa Problem 13190</br>
 * Rockabye Tobby</br>
 * Insert multiple medications into a priority queue. Order .given by timing and
 * priority (number in the input list). TLE when printing directly to
 * System.out. AC when using PrintWriter for output.
 * 
 * @author Malcolm Corney
 * @version 0.1 - 30/10/2024
 */
public class P13190 {

	public static void main(String[] args) throws Exception {
		new P13190().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			String[] tokens = in.readLine().split(" ");
			int N = Integer.parseInt(tokens[0]);
			int K = Integer.parseInt(tokens[1]);
			PriorityQueue<Medication> pq = new PriorityQueue<Medication>();

			// add medicines into pq
			for (int i = 0; i < N; i++) {
				tokens = in.readLine().split(" ");
				int time = Integer.parseInt(tokens[1]);
				pq.add(new Medication(i, time, time, tokens[0]));
			}

			// list the doses
			for (int i = 0; i < K; i++) {
				Medication m = pq.poll();
//				System.out.printf("%d %s%n", m.time, m.name);
				out.print(m.time);
				out.write(' ');
				out.write(m.name);
				out.println();
				m.time += m.every;
				pq.add(m);
			}
		}
		in.close();
		out.close();
	}

	class Medication implements Comparable<Medication> {
		String name;
		int priority;
		int time;
		int every;

		public Medication(int p, int t, int e, String n) {
			name = n;
			priority = p;
			time = t;
			every = e;
		}

		@Override
		public int compareTo(Medication o) {
			int diff = time - o.time;
			if (diff == 0) {
				diff = priority - o.priority;
			}
			return diff;
		}

		@Override
		public String toString() {
			return String.format("%d %s", time, name);
		}
	}
}
