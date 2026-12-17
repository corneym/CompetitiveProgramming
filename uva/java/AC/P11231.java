import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem 11231</br>
 * Black and White Painting</br>
 * How many 8x8 grids with white square in bottom right corner in a larger grid,
 * bottom right corner colour given.</br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 11/11/2024
 */
public class P11231 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		String line = in.readLine();
		String[] tokens = line.split(" ");
		int rows = Integer.parseInt(tokens[0]);
		int cols = Integer.parseInt(tokens[1]);
		int boards = 0;
		boolean white = Integer.parseInt(tokens[2]) == 1;
		while (!(rows == 0 && cols == 0 && !white)) {
			boards = 0;
			if (white) {
				if (rows == 8) {
					boards = (cols - 8) / 2 + 1;
				} else if (cols == 8) {
					boards = (rows - 8) / 2 + 1;
				} else {
					boards = ((rows - 8) / 2 + 1) * ((cols - 8) / 2 + 1) + ((cols - 9) / 2 + 1) * ((rows - 9) / 2 + 1);
				}
			} else {
				if (rows == 8 && cols == 8) {
					boards = 0;
				} else if (rows == 8) {
					boards = (cols - 9) / 2 + 1;
				} else if (cols == 8) {
					boards = (rows - 9) / 2 + 1;
				} else {
					boards = ((rows - 9) / 2 + 1) * ((cols - 8) / 2 + 1) + ((cols - 9) / 2 + 1) * ((rows - 8) / 2 + 1);
				}
			}
			out.println(boards);
			line = in.readLine();
			tokens = line.split(" ");
			rows = Integer.parseInt(tokens[0]);
			cols = Integer.parseInt(tokens[1]);
			white = Integer.parseInt(tokens[2]) == 1;
		}

		in.close();
		out.close();
	}

}
