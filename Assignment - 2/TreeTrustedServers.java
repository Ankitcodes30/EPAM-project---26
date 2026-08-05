import java.io.*;
import java.util.*;

public class TreeTrustedServers {
    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        long k = (long) st.nval;

        long[] key = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            st.nextToken();
            key[i] = (long) st.nval;
        }

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < n - 1; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        long[] pathXor = new long[n + 1];
        boolean[] visited = new boolean[n + 1];
        long trustedCount = 0;

        Deque<Integer> queue = new ArrayDeque<>();
        pathXor[1] = key[1];
        visited[1] = true;
        if (pathXor[1] >= k) trustedCount++;
        queue.add(1);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    pathXor[v] = pathXor[u] ^ key[v];
                    if (pathXor[v] >= k) trustedCount++;
                    queue.add(v);
                }
            }
        }

        System.out.println(trustedCount);
    }
}
