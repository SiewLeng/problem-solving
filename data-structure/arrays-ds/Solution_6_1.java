// https://www.hackerrank.com/challenges/crush/problem?isFullScreen=true

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Solution_6_1 {

    public static long arrayManipulation(int n, int[][] queries) {
        // A[i] = array A at index i
        // D[i] = A[i] - A[i - 1],
        // i starts at 0
        // A[-1] = A[0]  = 0 at the start
        long[] D = new long[n];
        for (int[] query: queries) {
            int a = query[0];
            int b = query[1];
            int k = query[2];
            // value k added starts at index (a - 1)
            D[a - 1] += k;
            // if (b - 1) + 1 <= n - 1, value k added ends at index (b - 1)
            if (b <= n - 1 ) {
                D[b] -= k;
            }
        }
        long[] A = new long[n];
        A[0] = 0 + D[0]; // A[0] = A[-1] + D[0]
        long max = A[0];
        for (int i = 1; i < n; i++) {
           A[i] = D[i] + A[i - 1];
           if (A[i] > max) max = A[i];
        }
        return max;
    }

    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int[] input = Utility.convertLineToIntArray(br.readLine());
            int n = input[0];
            int queriesSize = input[1];
            int[][] queries = new int[queriesSize][3];
            for (int i = 0; i < queriesSize; i++) {
                queries[i] = Utility.convertLineToIntArray(br.readLine());
            }
            bw.write(arrayManipulation(n, queries) + "\n");
        } catch (Exception e) {
        }
    }
}
