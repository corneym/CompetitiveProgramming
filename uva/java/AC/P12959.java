import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 * UVa Problem 12959</br>
 * Strategy Game</br>
 * Keep track of total points for each player. Report on winner. Take care with
 * ties. Ties are broken by the last player to have the maximum score being
 * declared the winner.
 */
public class P12959 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line;
		while ((line = in.readLine()) != null) {
			String[] tokens = line.split(" ");
			int players = Integer.parseInt(tokens[0]);
			int rounds = Integer.parseInt(tokens[1]);
			int[] scores = new int[players];
			tokens = in.readLine().split(" ");
			int max = 0;
			int winner = 0;
			for (int round = 0; round < rounds; round++) {
				for (int player = 0; player < players; player++) {
					scores[player] += Integer.parseInt(tokens[round * players + player]);
					if (scores[player] >= max) {
						max = scores[player];
						winner = player;
					}
				}
			}
			System.out.println(winner + 1);
		}
		in.close();
	}

	public static void working(String[] args) throws Exception {
		Scanner in = new Scanner(System.in);
		while (in.hasNextInt()) {
			int players = in.nextInt();
			int rounds = in.nextInt();
			int[] scores = new int[players];
			int max = 0;
			int winner = 0;
			for (int round = 0; round < rounds; round++) {
				for (int player = 0; player < players; player++) {
					scores[player] += in.nextInt();
					if (scores[player] >= max) {
						max = scores[player];
						winner = player;
					}
				}
			}
			System.out.println(winner + 1);
		}
		in.close();
	}
}
