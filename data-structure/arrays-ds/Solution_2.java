// https://www.hackerrank.com/challenges/2d-array/problem?isFullScreen=true

import java.util.Arrays;
import java.util.Scanner;

public class Solution_2 {

    public static int maxHourGlassSum(int[][] arr) {
        // x = row, y = column
        // x,y = top left corner of the hour glass
        int maxSum = Integer.MIN_VALUE;
        for (int x = 0; x <= 3; x++) {
            for (int y = 0; y <= 3; y++) {
                int top = arr[x][y] + arr[x][y+1] + arr[x][y+2];
                int middle = arr[x+1][y+1];
                int last = arr[x+2][y] + arr[x+2][y+1] + arr[x+2][y+2];
                int sum = top + middle + last;
                if (sum > maxSum) maxSum = sum;
            }
        }
        return maxSum;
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
            int[][] arr = new int[6][]; 
            for (int count = 0; count < 6; count++) {
                arr[count] = convertLineToIntArray(sc.nextLine());
            }
            System.out.println(maxHourGlassSum(arr));
        }
    }
}
