import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.PriorityQueue;

/**
 * UVa Problem 1203</br>
 * Argus</br>
 * Insert multiple Query into a priority queue. Order given by timing and
 * priority (the query number). AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 30/10/2024
 */
public class P01203 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P01203().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		String line = in.readLine();
		PriorityQueue<Query> pq = new PriorityQueue<Query>();
		while (!line.equals("#")) {
			String[] tokens = line.split("\\s+");
			int time = Integer.parseInt(tokens[2]);
			pq.add(new Query(Integer.parseInt(tokens[1]), time, time));
			line = in.readLine();
		}
		int K = Integer.parseInt(in.readLine());
		for (int k = 0; k < K; k++) {
			Query q = pq.poll();
			out.println(q.query);
			q.time += q.every;
			pq.add(q);
		}
		in.close();
		out.close();
	}

	class Query implements Comparable<Query> {
		int query;
		int time;
		int every;

		public Query(int q, int t, int e) {
			query = q;
			time = t;
			every = e;
		}

		@Override
		public int compareTo(Query o) {
			int diff = time - o.time;
			if (diff == 0) {
				diff = query - o.query;
			}
			return diff;
		}

		@Override
		public String toString() {
			return String.format("%d %d", time, query);
		}
	}

}
