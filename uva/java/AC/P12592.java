import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;

/**
 * UVa Problem 12592</br>
 * Slogan Learning of Princess</br>
 * Read N call and response pairs into a map.</br>
 * Read M calls, make responses.
 * 
 * @version 0.1 - 28/10/2024
 */
public class P12592 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		HashMap<String, String> map = new HashMap<String, String>();
		int N = Integer.parseInt(in.readLine());
		for (int i = 0; i < N; i++) {
			map.put(in.readLine(), in.readLine());
		}
		int M = Integer.parseInt(in.readLine());
		for (int i = 0; i < M; i++) {
			System.out.println(map.get(in.readLine()));
		}
		in.close();
	}

}
