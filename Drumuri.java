import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Drumuri {
	private static final long INF = Long.MAX_VALUE;

	public static void main(String[] args) {
		String inputPath = "drumuri.in";
		String outputPath = "drumuri.out";

		try {
			MyScanner fin = new MyScanner(new FileReader(inputPath));
			final PrintWriter fout = new PrintWriter(
					new BufferedWriter(new FileWriter(outputPath)));

			int N = fin.nextInt();
			int M = fin.nextInt();

			Graph graph = new Graph(N);
			Graph reverseGraph = new Graph(N);

			// Read and build the graph
			for (int i = 0; i < M; i++) {
				int u = fin.nextInt();
				int v = fin.nextInt();
				long cost = fin.nextLong();
				graph.addEdge(u, v, cost);

				// Inverted edge for the reverse graph
				reverseGraph.addEdge(v, u, cost);
			}

			int x = fin.nextInt();
			int y = fin.nextInt();
			int z = fin.nextInt();

			// Run Dijkstra's algorithm from x and y for the graph and from z for the reverse graph
			long[] distFromX = dijkstra(graph, x);
			long[] distFromY = dijkstra(graph, y); 
			long[] distToZ = dijkstra(reverseGraph, z);

			// Find the minimum cost to reach z from x and y in total
			long minCost = INF;
			for (int i = 1; i <= N; i++) {
				if (distFromX[i] != INF
						&& distFromY[i] != INF
						&& distToZ[i] != INF) {
					minCost = Math.min(minCost, distFromX[i] + distFromY[i] + distToZ[i]);
				}
			}

			fout.println(minCost);
			fout.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static long[] dijkstra(Graph graph, int start) {
		int n = graph.size();
		long[] dist = new long[n + 1];

		// Initialize the distances with infinity
		Arrays.fill(dist, INF);
		dist[start] = 0;

		// Priority queue to store the vertices to visit based on the edge cost
		PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingLong(e -> e.cost));
		pq.add(new Edge(start, start, 0));

		while (!pq.isEmpty()) {
			Edge edge = pq.poll();
			int u = edge.to;

			if (edge.cost > dist[u]) {
				continue;
			}

			// Relax the edges
			for (Edge neighbor : graph.getNeighbors(u)) {
				int v = neighbor.to;
				long newDist = dist[u] + neighbor.cost;

				// Update the distance if a shorter path is found
				if (newDist < dist[v]) {
					dist[v] = newDist;
					pq.add(new Edge(u, v, newDist));
				}
			}
		}

		return dist;
	}

	private static class Graph {
		private List<List<Edge>> adj;

		public Graph(int numVertices) {
			adj = new ArrayList<>(numVertices + 1);
			for (int i = 0; i <= numVertices; i++) {
				adj.add(new ArrayList<>());
			}
		}

		public void addEdge(int u, int v, long cost) {
			adj.get(u).add(new Edge(u, v, cost));
		}

		public List<Edge> getNeighbors(int u) {
			return adj.get(u);
		}

		public int size() {
			return adj.size() - 1;
		}
	}

	private static class Edge {
		int from, to;
		long cost;

		Edge(int from, int to, long cost) {
			this.from = from;
			this.to = to;
			this.cost = cost;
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
