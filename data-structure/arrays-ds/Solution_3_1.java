// https://www.hackerrank.com/challenges/dynamic-array/problem?isFullScreen=true

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Solution_3_1 {

    public static void processQueries(int arrSize, int[][] queries) {
        int lastAnswer = 0;
        List<Integer> lastAnswers = new ArrayList<>();
        int[][] arr = new int[arrSize][0];
        for (int[] query: queries) {
            int queryType = query[0];
            int x = query[1];
            int y = query[2];
            switch(queryType) {
                case 1: {
                    int idx = (x ^ lastAnswer) % arrSize;
                    int[] newArr = new int[arr[idx].length + 1];
                    if (arr[idx].length > 0) {
                        // System.arraycopy(arr[idx], 0, newArr, 0, arr[idx].length);
                        newArr = Arrays.copyOfRange(arr[idx], 0, arr[idx].length + 1);
                    }
                    newArr[arr[idx].length] = y;
                    arr[idx] = newArr;
                    break;
                }
                case 2: {
                    int idx = (x ^ lastAnswer) % arrSize;
                    lastAnswer = arr[idx][y % arr[idx].length];
                    lastAnswers.add(lastAnswer);
                    break;
                }
            }
        }
        for (int element:lastAnswers) {
            System.out.println(element);
        }
    }

    public static int[] convertLineToIntArray(String s) {
        int[] arr = Arrays.stream(s.split(" "))
            .map(i -> Integer.valueOf(i))
            .mapToInt(n -> n)
            .toArray();
        return arr;
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int[] r = convertLineToIntArray(sc.nextLine());
            int arrSize = r[0];
            int numOfQueries = r[1];
            int[][] queries = new int[numOfQueries][3];
            for (int i = 0; i < numOfQueries; i++) {
                queries[i] = convertLineToIntArray(sc.nextLine());
            }
            processQueries(arrSize, queries);
        } catch (Exception e) {
        }
    }
    
}
