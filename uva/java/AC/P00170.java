import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Stack;

/**
 * UVa Problem 170</br>
 * Clock Patience</br>
 * 
 * @author corneym - 20/01/2013
 * 
 */
public class P00170 {
	// public class Main {

	public static void main(String[] args) throws IOException {
		new P00170().run();
		// new Main().run();
	}

	@SuppressWarnings("unchecked")
	private void run() throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

		String line, tokens[];
		int count;
		Stack<Card> deck, piles[];
		Card current;
		line = in.readLine();
		while (!line.equals("#")) {

			// init
			tokens = line.split(" ");
			deck = new Stack<Card>();
			piles = new Stack[13];
			for (int i = 0; i < 13; i++) {
				piles[i] = new Stack<Card>();
			}
			count = 1;

			// read the cards
			for (int i = 0; i < 4; i++) {
				tokens = line.split(" ");
				for (int j = 0; j < 13; j++) {
					deck.push(new Card(tokens[j]));
				}
				line = in.readLine();
			}

			for (int i = 0; i < 4; i++) {
				for (int j = 0; j < 13; j++) {
					piles[j].push(deck.pop());
				}
			}

			// play
			current = piles[12].pop();
			while (!piles[current.rank].isEmpty()) {
				current = piles[current.rank].pop();
				count++;
			}
			out.printf("%02d,%s%n", count, current);
		}

		out.close();
	}

	class Card {
		int rank;
		String card;

		Card(String str) {
			card = str;
			switch (str.charAt(0)) {
			case 'A':
				rank = 0;
				break;
			case '2':
				rank = 1;
				break;
			case '3':
				rank = 2;
				break;
			case '4':
				rank = 3;
				break;
			case '5':
				rank = 4;
				break;
			case '6':
				rank = 5;
				break;
			case '7':
				rank = 6;
				break;
			case '8':
				rank = 7;
				break;
			case '9':
				rank = 8;
				break;
			case 'T':
				rank = 9;
				break;
			case 'J':
				rank = 10;
				break;
			case 'Q':
				rank = 11;
				break;
			case 'K':
				rank = 12;
				break;
			}
		}

		@Override
		public String toString() {
			return card;
		}
	}

}
