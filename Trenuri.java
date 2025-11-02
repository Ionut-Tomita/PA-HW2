import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;

public class Trenuri {

	public static void main(String[] args) {
		String inputPath = "trenuri.in";
		String outputPath = "trenuri.out";

		try {
			MyScanner fin = new MyScanner(new FileReader(inputPath));
			final PrintWriter fout = new PrintWriter(new BufferedWriter(
					new FileWriter(outputPath)));

			String startCity = fin.next();
			String endCity = fin.next();
			int M = fin.nextInt();

			Graph graph = new Graph();

			// Read and build the graph
			for (int i = 0; i < M; ++i) {
				String u = fin.next();
				String v = fin.next();
				graph.addEdge(u, v);
			}

			// Topological sort the graph
			List<String> sorted = topologicalSort(graph);

			// Count the maximum number of distinct cities
			int result = countMaxCities(sorted, graph, startCity, endCity);

			fout.println(result);
			fout.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static int countMaxCities(
			List<String> sorted, Graph graph, String startCity, String endCity) {

		Map<String, Integer> dp = new HashMap<>();

		dp.put(startCity, 1);
		for (String node : sorted) {
			if (dp.containsKey(node)) {
				for (String neighbour : graph.getNeighbors(node)) {
					dp.put(neighbour, Math.max(dp.getOrDefault(neighbour, 0), dp.get(node) + 1));
				}
			}
		}

		return dp.get(endCity);
	}

	private static List<String> topologicalSort(Graph graph) {
		Map<String, Integer> dependencies = new HashMap<>();

		// Count the number of dependencies for each vertex
		for (String city : graph.adj.keySet()) {
			dependencies.putIfAbsent(city, 0);
			for (String neighbour : graph.getNeighbors(city)) {

				if (dependencies.containsKey(neighbour)) {
					dependencies.put(neighbour, dependencies.get(neighbour) + 1);
				} else {
					dependencies.put(neighbour, 1);
				}
			}
		}

		// Add the nodes without dependencies to the queue
		Queue<String> q = new LinkedList<>();

		for (String city : dependencies.keySet()) {
			if (dependencies.get(city) == 0) {
				q.add(city);
			}
		}

		// Perform the topological sort
		List<String> result = new ArrayList<>();

		while (!q.isEmpty()) {
			String node = q.poll();
			result.add(node);

			for (String neighbour : graph.getNeighbors(node)) {
				dependencies.put(neighbour, dependencies.get(neighbour) - 1);
				if (dependencies.get(neighbour) == 0) {
					q.add(neighbour);
				}
			}
		}

		return result;
	}

	private static class Graph {
		private Map<String, List<String>> adj;

		public Graph() {
			adj = new HashMap<>();
		}

		public void addEdge(String u, String v) {
			if (!adj.containsKey(u)) {
				adj.put(u, new ArrayList<>());
			}
			adj.get(u).add(v);
		}

		public List<String> getNeighbors(String u) {
			return adj.getOrDefault(u, new ArrayList<>());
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
