import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 11878</br>
 * Homework checker</br>
 * Parse input for an addition or subtraction and check the answer.
 */
public class P11878 {
//public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line = null;
		int correct = 0;
		while ((line = in.readLine()) != null) {
			if (line.charAt(line.length() - 1) != '?') {
				String[] tokens = line.split("=");
				int answer = Integer.parseInt(tokens[1]);
				if (tokens[0].contains("+")) {
					String[] addends = tokens[0].split("\\+");
					if (Integer.parseInt(addends[0]) + Integer.parseInt(addends[1]) == answer) {
						correct++;
					}
				} else {
					String[] subtractends = tokens[0].split("-");
					if (Integer.parseInt(subtractends[0]) - Integer.parseInt(subtractends[1]) == answer) {
						correct++;
					}
				}
			}
		}
		System.out.println(correct);
		in.close();
	}
}
