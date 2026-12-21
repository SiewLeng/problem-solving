// https://www.hackerrank.com/challenges/array-left-rotation/problem?isFullScreen=true

import java.util.Scanner;

public class Solution_4 {

    public static void leftRotation(int[] arr, int d) {
        int[] newArr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int newIndex = ((i - d) + arr.length) % arr.length;
            newArr[newIndex] = arr[i];
        }
        System.arraycopy(newArr, 0, arr, 0, arr.length);
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int arrSize = sc.nextInt();
            int d = sc.nextInt();
            int[] arr = new int[arrSize];
            for (int i = 0; i < arrSize; i++) {
                arr[i] = sc.nextInt();
            }
            leftRotation(arr, d);
            Utility.printIntArray(arr);
        } catch (Exception e) {
        }
        
    }
    
}
