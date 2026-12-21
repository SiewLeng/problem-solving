// https://www.hackerrank.com/challenges/crush/problem?isFullScreen=true

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class Solution_6 {


    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int[] input = Utility.convertLineToIntArray(br.readLine());
            int n = input[0];
            int queriesSize = input[1];
            List<List<Integer>> queries = new ArrayList<>();
            for (int i = 0; i < queriesSize; i++) {
                queries.add(Utility.convertLineToIntArrayList(br.readLine()));
            }
            System.out.println("n: " + n);
            System.out.println(queries.get(0));
            System.out.println(queries.get(1));
            System.out.println(queries.get(2));
        } catch (Exception e) {
        }
    }
    
}
