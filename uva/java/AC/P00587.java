import java.util.Scanner;

/**
 * UVa Problem 587</br>
 * There's treasure everywhere!</br>
 * Instructions given in distance and compass points to move to a final
 * destination. Report final destination and distance to destination. Update x
 * and y positions as you go. 45 deg directions need to use Pythagorus to
 * calculate x and y from hypotenuse (distance).
 * 
 */
public class P00587 {
//public class Main {

	public static void main(String[] args) {
		new P00587().run();
//		new Main().run();
	}

	private void run() {
		Scanner in = new Scanner(System.in);
		String line = in.nextLine();
		int N = 1;
		while (!line.equals("END")) {

			// process line
			System.out.printf("Map #%d%n", N++);
			char[] chars = line.toCharArray();
			double x = 0.0;
			double y = 0.0;
			int xMult = 0;
			int yMult = 0;
			int distance = 0;
			for (int i = 0; i < chars.length; i++) {
				char ch = chars[i];
				if (ch == ',' || ch == '.') {
					if (xMult == 0 || yMult == 0) {
						x += xMult * distance;
						y += yMult * distance;
					} else {
						double delta = Math.sqrt(distance * distance / 2.0);
						x += xMult * delta;
						y += yMult * delta;
					}
					xMult = 0;
					yMult = 0;
					distance = 0;
				} else if (ch >= '0' && ch <= '9') {
					distance = distance * 10 + (ch - '0');
				} else {
					switch (ch) {
					case 'N':
						yMult = 1;
						break;
					case 'S':
						yMult = -1;
						break;
					case 'E':
						xMult = 1;
						break;
					case 'W':
						xMult = -1;
						break;
					}
				}
			}
			System.out.printf("The treasure is located at (%.3f,%.3f).%n", x, y);
			System.out.printf("The distance to the treasure is %.3f.%n", Math.sqrt(x * x + y * y));
			System.out.println();
			distance = 0;
			x = 0.0;
			y = 0.0;

			line = in.nextLine();
		}
		in.close();
	}
}
