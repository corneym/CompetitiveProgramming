
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P01471.java</br>
 * Defense Lines</br>
 * Looks like Longest Increasing Subsequence
 * 
 * @author Malcolm Corney
 * @version 0.1 - 18/11/2025
 */
public class P01471 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P01471().run();
//		new Main().run();
	}

	int[] LISFast(int[] data) {
		int N = data.length;
		int[] minima = new int[N];
		int[] predecessor = new int[N];
		minima[0] = 0;
		predecessor[0] = -1;
		int length = 1;

		for (int i = 1; i < N; i++) {
			int stack = search(minima, data, i, length);
			predecessor[i] = stack == -1 ? -1 : minima[stack];
			if (stack == length - 1 || data[i] < data[minima[stack + 1]]) {
				minima[stack + 1] = i;
				if (stack + 2 > length) {
					length = stack + 2;
				}
			}
		}
		int[] LIS = new int[length];
		int size = length - 1;
		int p = minima[size];
		while (size >= 0) {
			LIS[size] = data[p];
			p = predecessor[p];
			size--;
		}
		return LIS;
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);

		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			int N = Integer.parseInt(in.readLine());
			String[] tokens = in.readLine().split(" ");
			int[] data = new int[N];
			for (int i = 0; i < N; i++) {
				data[i] = Integer.parseInt(tokens[i]);
			}
			System.out.println(LISFast(data).length);
		}

		in.close();
		out.close();
	}

	int search(int[] minima, int[] data, int i, int length) {
		int lo = 0;
		int hi = length - 1;
		while (lo <= hi) {
			int mid = (lo + hi) / 2;
			if (data[minima[mid]] < data[i]) {
				lo = mid + 1;
			} else {
				hi = mid - 1;
			}
		}
		return hi;
	}

}
