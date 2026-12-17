import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 * UVa 12148</br>
 * Electricity</br>
 * 
 * @author corneym - 20/01/2014
 * 
 */
public class P12148 {
	// public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws IOException {
		new P12148().run();
		// new Main().run();
	}

	void run() throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

		int N, day, month, year, reading, count, total;
		String tokens[];
		Reading data[];

		while (true) {
			N = Integer.parseInt(in.readLine());
			if (N == 0) {
				break;
			}
			data = new Reading[N];
			for (int i = 0; i < N; i++) {
				tokens = in.readLine().split(" ");
				day = Integer.parseInt(tokens[0]);
				month = Integer.parseInt(tokens[1]) - 1;
				year = Integer.parseInt(tokens[2]);
				reading = Integer.parseInt(tokens[3]);
				data[i] = new Reading(day, month, year, reading);
			}
			Arrays.sort(data);
			count = 0;
			total = 0;
			for (int i = 1; i < N; i++) {
				data[i - 1].date.add(Calendar.DAY_OF_MONTH, 1);
				if (data[i - 1].date.get(Calendar.DATE) == data[i].date.get(Calendar.DATE)
						&& data[i - 1].date.get(Calendar.MONTH) == data[i].date.get(Calendar.MONTH)
						&& data[i - 1].date.get(Calendar.YEAR) == data[i].date.get(Calendar.YEAR)) {
					count++;
					total += data[i].reading - data[i - 1].reading;
				}
			}
			out.printf("%d %d%n", count, total);
		}

		out.close();
	}

	class Reading implements Comparable<Reading> {

		GregorianCalendar date;
		int reading;

		Reading(int day, int month, int year, int _reading) {
			date = new GregorianCalendar(year, month, day);
			reading = _reading;
		}

		@Override
		public int compareTo(Reading other) {
			return date.compareTo(other.date);
		}

	}
}
