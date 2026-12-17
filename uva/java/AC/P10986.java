import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.Vector;

/**
 * Sending Email - UVa 10986
 * 
 * @author Malcolm. Created 12/06/2013. --> TLE 16/01/2014 - Changed IO to
 *         BufferedReader/Writer --> TLE 10/7/2014 - Changed from adjacency
 *         matrix implementation to adjacency list implementation from
 *         Competitive Programming book 10/7/2014 - Changed distance Vector from
 *         book code to array.
 */
public class P10986 {
	// public class Main {
	static final int INF = 1000000000;

	public static void main(String[] args) throws IOException {
		new P10986().run();
		// new Main().run();
	}

	void run() throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		// PrintWriter out = new PrintWriter(new BufferedWriter(new
		// OutputStreamWriter(System.out)));
		String tokens[];

		int T = Integer.parseInt(in.readLine());
		int V, E, src, dst;
		for (int t = 1; t <= T; t++) {
			// System.out.println(t);
			tokens = in.readLine().split(" ");
			V = Integer.parseInt(tokens[0]);
			E = Integer.parseInt(tokens[1]);
			src = Integer.parseInt(tokens[2]);
			dst = Integer.parseInt(tokens[3]);
			// System.out.printf("%d %d %d %d%n", V, E, src, dst);

			// initialise the adjacency list
			Vector<Vector<Edge>> adjacencyList = new Vector<Vector<Edge>>();
			for (int i = 0; i < V; i++) {
				adjacencyList.add(new Vector<Edge>());
			}

			// read the edges
			for (int i = 0; i < E; i++) {
				tokens = in.readLine().split(" ");
				int u = Integer.parseInt(tokens[0]);
				int v = Integer.parseInt(tokens[1]);
				int w = Integer.parseInt(tokens[2]);
				// System.out.printf("%d %d %d%n", u, v, w);
				adjacencyList.get(u).add(new Edge(v, w));
				adjacencyList.get(v).add(new Edge(u, w));
			}

			// dijkstra
			int[] dist = new int[V];
			for (int i = 0; i < V; i++) {
				dist[i] = INF;
			}
			dist[src] = 0;

			PriorityQueue<Edge> pq = new PriorityQueue<Edge>();
			pq.add(new Edge(src, 0));

			while (!pq.isEmpty()) {
				Edge u = pq.poll();
				if (u.w > dist[u.id])
					continue;
				for (Edge v : adjacencyList.get(u.id)) {
					if (dist[u.id] + v.w < dist[v.id]) {
						dist[v.id] = dist[u.id] + v.w;
						pq.add(new Edge(v.id, dist[v.id]));
					}
				}
			}

			System.out.printf("Case #%d: ", t);
			if (dist[dst] == INF) {
				System.out.println("unreachable");
			} else {
				System.out.println(dist[dst]);
			}
		}
		in.close();
		// out.close();
	}

	/**
	 * Edge represents adjacency id and weight and is stored in the index of the
	 * starting vertex
	 */
	class Edge implements Comparable<Edge> {
		int id;
		int w;

		Edge(int _id, int _w) {
			id = _id;
			w = _w;
		}

		@Override
		public int compareTo(Edge other) {
			int delta = w - other.w;
			if (delta == 0) {
				delta = id - other.id;
			}
			return delta;
		}
	}
}
