import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;



public class Numarare {
	private static final int MOD = 1000000007;

	public static void main(String[] args) {
		String inputPath = "numarare.in";
		String outputPath = "numarare.out";
		try {
			MyScanner fin = new MyScanner(new FileReader(inputPath));
			final PrintWriter fout = new PrintWriter(new BufferedWriter(
					new FileWriter(outputPath)));

			int n = fin.nextInt();
			int m = fin.nextInt();

			Set<Edge> commonEdges = new HashSet<>();
			Graph commonG = new Graph(n);

			// Read the edges of the first graph
			for (int i = 0; i < m; i++) {
				int u = fin.nextInt();
				int v = fin.nextInt();

				commonEdges.add(new Edge(u, v));
			}

			// Read the edges of the second graph and build the common graph
			for (int i = 0; i < m; i++) {
				int u = fin.nextInt();
				int v = fin.nextInt();

				if (commonEdges.contains(new Edge(u, v))) {
					commonG.addEdge(u, v);
				}
			}

			// Topological sort the common graph
			List<Integer> sorted = topologicalSort(commonG);

			// Count the number of paths
			int result = countPaths(sorted, commonG, n);

			fout.println(result);
			fout.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static int countPaths(List<Integer> sorted, Graph commonG, Integer n) {
		int[] dp = new int[n + 1];

		dp[1] = 1;
		for (int node : sorted) {
			for (int neighbour : commonG.getNeighbors(node)) {
				dp[neighbour] = (dp[neighbour] + dp[node]) % MOD;
			}
		}

		return dp[n];
	}

	private static List<Integer> topologicalSort(Graph g) {

		// Count the number of dependencies for each vertex
		int[] dependencies = new int[g.size()];

		for (int i = 1; i < g.size(); i++) {
			for (int neighbour : g.getNeighbors(i)) {
				dependencies[neighbour]++;
			}
		}

		// Add the nodes without dependencies to the queue
		Queue<Integer> q = new LinkedList<>();

		for (int i = 1; i < g.size(); i++) {
			if (dependencies[i] == 0) {
				q.add(i);
			}
		}

		// Perform the topological sort
		List<Integer> result = new ArrayList<>();

		while (!q.isEmpty()) {

			int node = q.poll();
			result.add(node);

			// Remove the dependencies of the current node
			for (int neighbour : g.getNeighbors(node)) {
				dependencies[neighbour]--;

				// If the neighbour has no more dependencies, add it to the queue
				if (dependencies[neighbour] == 0) {
					q.add(neighbour);
				}
			}
		}

		return result;
	}

	private static class Graph {
		private List<List<Integer>> adj;

		public Graph(int numVertices) {
			adj = new ArrayList<>(numVertices + 1);
			for (int i = 0; i <= numVertices; i++) {
				adj.add(new ArrayList<>());
			}
		}

		public void addEdge(int u, int v) {
			adj.get(u).add(v);
		}

		public List<Integer> getNeighbors(int u) {
			return adj.get(u);
		}

		public int size() {
			return adj.size();
		}
	}

	private static class Edge {
		int u, v;

		Edge(int u, int v) {
			this.u = u;
			this.v = v;
		}

		@Override
		public boolean equals(Object o) {
			Edge edge = (Edge) o;
			return u == edge.u && v == edge.v;
		}

		@Override
		public int hashCode() {
			return Objects.hash(u, v);
		}
	}

	private static class MyScanner {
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
