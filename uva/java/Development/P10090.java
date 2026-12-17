
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P10090.java</br>
 * ...</br>
 * 
 * @author Malcolm Corney
 * @version 0.1 -
 */
public class P10090 {

	public static void main(String[] args) throws Exception {
		new P10090().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);

		int total = Integer.parseInt(in.readLine());
		while (total != 0) {
			String[] tokens1 = in.readLine().split(" ");
			String[] tokens2 = in.readLine().split(" ");
			int n1 = Integer.parseInt(tokens1[1]);
			int n2 = Integer.parseInt(tokens2[1]);

			int c1 = Integer.parseInt(tokens1[0]);
			int c2 = Integer.parseInt(tokens2[0]);

			total = Integer.parseInt(in.readLine());
		}

		in.close();
		out.close();
	}
}
