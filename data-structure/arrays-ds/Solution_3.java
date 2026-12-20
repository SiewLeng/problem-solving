
import java.util.Scanner;

// https://www.hackerrank.com/challenges/dynamic-array/problem?isFullScreen=true

public class Solution_3 {

    public static void processQueries(int arrSize, int[][] queries) {
        int lastAnswer = 0;
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int[] r = Solution_2.convertLineToIntArray(sc.nextLine());
            int arrSize = r[0];
            int numOfQueries = r[1];
            int[][] queries = new int[5][3];
            for (int i = 0; i < numOfQueries; i++) {
                queries[i] = Solution_2.convertLineToIntArray(sc.nextLine());
            }
            processQueries(arrSize, queries);
        } catch (Exception e) {
        }
    }
    
}
