import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] A = new long[n];

        for (int i = 0; i < n; i++) {
            A[i] = sc.nextLong();
        }

        long K = sc.nextLong();

        //Check feasibility
        long rem = A[0] % K;
        for (int i = 1; i < n; i++) {
            if (A[i] % K != rem) {
                System.out.println(-1);
                return;
            }
        }

        // Normalize
        long[] B = new long[n];
        for (int i = 0; i < n; i++) {
            B[i] = A[i] / K;
        }

        // sorting to find median
        Arrays.sort(B);
        long median = B[n / 2];

        //calculate total operations
        long operations = 0;
        for (int i = 0; i < n; i++) {
            operations += Math.abs(B[i] - median);
        }

        System.out.println(operations);
    }
}