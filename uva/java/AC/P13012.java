import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 13012</br>
 * Identifying tea</br>
 * Read a number, read 5 numbers and count how many match. Can it really be that
 * easy?
 */
public class P13012 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line1 = null;
		while ((line1 = in.readLine()) != null) {
			int count = 0;
			String[] tokens = in.readLine().split(" ");
			for (int i = 0; i < tokens.length; i++) {
				if (tokens[i].equals(line1)) {
					count++;
				}
			}
			System.out.println(count);
		}
		in.close();
	}
}
