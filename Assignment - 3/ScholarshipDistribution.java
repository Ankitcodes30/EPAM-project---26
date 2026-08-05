import java.io.*;
import java.util.*;

public class ScholarshipDistribution {
    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        long budget = (long) st.nval;

        int[] scholarship = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            scholarship[i] = (int) st.nval;
        }

        Arrays.sort(scholarship);

        long spent = 0;
        int count = 0;
        for (int amount : scholarship) {
            if (spent + amount > budget) break;
            spent += amount;
            count++;
        }

        System.out.println(count);
    }
}
