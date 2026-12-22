// https://www.hackerrank.com/challenges/crush/problem?isFullScreen=true

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Solution_6_wrong {

    public static long arrayManipulation(int n, int[][] queries) {
        long[] zerosArray = new long[n];
        long max = 0;
        for (int i = 0; i < queries.length; i++) {
            int a = queries[i][0];
            int b = queries[i][1];
            int k = queries[i][2];
            for (int j = a - 1; j <= b - 1; j++) {
                zerosArray[j] += k;
                if (zerosArray[j]> max) {
                    max = zerosArray[j];
                }
            }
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
