import java.util.*;

public class pro3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();  // size of array
        int q = sc.nextInt();  // number of queries

        long[] arr = new long[n + 2]; // using n+2 to safely apply difference array updates

        for (int i = 0; i < q; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            long k = sc.nextLong();

            arr[a] += k;       // add at start
            arr[b + 1] -= k;   // subtract after end
        }

        long max = Long.MIN_VALUE;
        long current = 0;

        // prefix sum to construct final values & track maximum
        for (int i = 1; i <= n; i++) {
            current += arr[i];
            if (current > max) {
                max = current;
            }
        }

        System.out.println(max);
    }
}
