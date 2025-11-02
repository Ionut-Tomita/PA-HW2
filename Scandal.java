import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Scandal {

	public static void main(String[] args) {
		String inputPath = "scandal.in";
		String outputPath = "scandal.out";
		try {
			MyScanner fin = new MyScanner(new FileReader(inputPath));
			final PrintWriter fout = new PrintWriter(new FileWriter(outputPath));





			fout.println(-1);


			fout.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	static class MyScanner {
		private BufferedReader br;
		private StringTokenizer st;

		public MyScanner(FileReader fileReader) {
			br = new BufferedReader(fileReader);
		}

		public String next() {
			while (st == null || !st.hasMoreElements()) {
				try {
					st = new StringTokenizer(br.readLine());
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			return st.nextToken();
		}

		public int nextInt() {
			return Integer.parseInt(next());
		}

		public long nextLong() {
			return Long.parseLong(next());
		}

		public double nextDouble() {
			return Double.parseDouble(next());
		}

		public String nextLine() {
			String str = "";
			try {
				str = br.readLine();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return str;
		}
	}
}
