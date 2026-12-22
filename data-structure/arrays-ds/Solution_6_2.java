// https://www.hackerrank.com/challenges/crush/problem?isFullScreen=true

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution_6_2 {

    public static Long arrayManipulation(int n, int[][] queries) {
        // A[i] = array A at index i
        // D[i] = A[i] - A[i - 1],
        // i starts at 0
        // A[-1] = A[0]  = 0 at the start
        Long[] DArray = new Long[n]; // all D[i] = null
        for (int i = 0; i < DArray.length; i++) {
            DArray[i] = Long.valueOf(0);
        }
        List<Long> D = new ArrayList<>(Arrays.asList(DArray));
        for (int[] query: queries) {
            int a = query[0];
            int b = query[1];
            int k = query[2];
            // value k added starts at index (a - 1)
            // D[a - 1] += k
            D.set(a - 1, D.get(a - 1) + k);
            // value k added ends at index (b - 1)
            // if (b - 1) + 1 <= n - 1, 
            if (b <= n - 1 ) {
                // D[b] -= k
                D.set(b, D.get(b) - k);
            }
        }
        Long[] AArray = new Long[n]; // all AArray[i] = null
        for (int i = 0; i < AArray.length; i++) {
            AArray[i] = Long.valueOf(0);
        }
        List<Long> A = new ArrayList<>(Arrays.asList(AArray));
        A.set(0, 0 + D.get(0)); // A[0] = A[-1] + D[0]
        Long max = A.get(0);
        for (int i = 1; i < n; i++) {
           // A[i] = D[i] + A[i - 1];
           A.set(i, D.get(i) + A.get(i - 1));
           if (A.get(i) > max) max = A.get(i);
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
