import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 10851</br>
 * 2D Hieroglyphs decoder</br>
 * Seems to be a binary encoding top to bottom inside the border.
 */
public class P10851 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			if (t > 0) {
				in.readLine();
			}
			char[][] glyphs = new char[10][];
			for (int i = 0; i < 10; i++) {
				glyphs[i] = in.readLine().toCharArray();
			}
			for (int col = 1; col < glyphs[0].length - 1; col++) {
				int sum = 0;
				int addend = 1;
				for (int row = 1; row < 10; row++) {
					if (glyphs[row][col] == '\\') {
						sum += addend;
					}
					addend *= 2;
				}
				System.out.print((char) sum);
			}
			System.out.println();
		}
		in.close();
	}
}
