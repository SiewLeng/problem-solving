// http://hackerrank.com/challenges/sparse-arrays/problem?isFullScreen=true

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Solution_5 {

    public static String[] getStringArray(BufferedReader br) throws IOException {
        int size = Utility.convertLineToInt(br.readLine());
        String[] arr = new String[size];
        for (int i = 0; i < size; i++) {
            arr[i] = Utility.convertLineToWord(br.readLine().trim());
        }
        return arr;
    }

    public static int numberOfTimeAppear(String word, String[] stringList) {
        int count = 0;
        for (String s : stringList) {
            if (word.equals(s)) {
                count++;
            }
        }
        return count;
    }

    public static int[] matchingString(String[] stringList, String[] queries) {
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            result[i] = numberOfTimeAppear(queries[i], stringList);
        }
        return result;
    }

    public static void main(String[] args) {
        try( 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            String[] stringList = getStringArray(br);
            String[] queries = getStringArray(br);
            int[] result = matchingString(stringList, queries);
            for (int r : result) {
                bw.write(r + "\n");
            }
        } catch (Exception e) {
        }
    }
    
}
