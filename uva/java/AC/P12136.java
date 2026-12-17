import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12136</br>
 * Schedule of a Married Man</br>
 * Read times, if there is overlap, he misses the meeting. Looks simple enough.
 */
public class P12136 {
//public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			String[] wife = in.readLine().split(" ");
			String[] meet = in.readLine().split(" ");
			int wifeStart = Integer.parseInt(wife[0].split(":")[0]) * 60 + Integer.parseInt(wife[0].split(":")[1]);
			int wifeEnd = Integer.parseInt(wife[1].split(":")[0]) * 60 + Integer.parseInt(wife[1].split(":")[1]);
			int meetStart = Integer.parseInt(meet[0].split(":")[0]) * 60 + Integer.parseInt(meet[0].split(":")[1]);
			int meetEnd = Integer.parseInt(meet[1].split(":")[0]) * 60 + Integer.parseInt(meet[1].split(":")[1]);
			if (meetEnd < wifeStart || meetStart > wifeEnd) {
				System.out.printf("Case %d: Hits Meeting%n", t);
			} else {
				System.out.printf("Case %d: Mrs Meeting%n", t);
			}
		}
		in.close();
	}
}
