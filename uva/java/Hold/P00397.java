import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 397</br>
 * Equation Elation</br>
 * Solve a mathematical expression one operation at a time (left to right).
 * Division and multiplication first.
 */
public class P00397 {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line = null;
		while ((line = in.readLine()) != null) {
			line = line.trim();
		}
		in.close();
	}

}
