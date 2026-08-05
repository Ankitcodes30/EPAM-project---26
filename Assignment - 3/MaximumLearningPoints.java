import java.io.*;
import java.util.*;

public class MaximumLearningPoints {
    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

        st.nextToken();
        int n = (int) st.nval;

        int[] points = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            points[i] = (int) st.nval;
        }

        if (n == 1) {
            System.out.println(points[0]);
            return;
        }

        int prev2 = points[0];
        int prev1 = Math.max(points[0], points[1]);
        for (int i = 2; i < n; i++) {
            int cur = Math.max(prev1, prev2 + points[i]);
            prev2 = prev1;
            prev1 = cur;
        }

        System.out.println(prev1);
    }
}
