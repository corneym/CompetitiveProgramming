import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12917</br>
 * Prop hunt!</br>
 * Strange game of hide and seek.
 */
public class P12917 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			int P = Integer.parseInt(tokens[0]);
			int H = Integer.parseInt(tokens[1]);
			int O = Integer.parseInt(tokens[2]);
			int diff = O - H;
			if (diff < P) {
				System.out.println("Hunters win!");
			} else {
				System.out.println("Props win!");
			}
		}
		in.close();
	}
}
