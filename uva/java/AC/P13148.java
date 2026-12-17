import java.util.HashSet;
import java.util.Scanner;

public class P13148 {
//public class Main {

	public static void main(String[] args) {
		HashSet<Integer> squares = new HashSet<Integer>();
		HashSet<Integer> cubes = new HashSet<Integer>();
		int i = 1;
		while (i * i < 100000000) {
			squares.add(i * i);
			if (i * i * i < 100000000) {
				cubes.add(i * i * i);
			}
			i++;
		}
		Scanner in = new Scanner(System.in);
		int value = 0;
		while ((value = in.nextInt()) != 0) {
			System.out.printf("%s%n", squares.contains(value) && cubes.contains(value) ? "Special" : "Ordinary");
		}
		in.close();
	}
}
