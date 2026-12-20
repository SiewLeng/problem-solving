// https://www.hackerrank.com/challenges/arrays-ds/problem?isFullScreen=true

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Solution_1 {

    public static void reverseArray(int[] arr) {
        int[] reverseArray = new int[arr.length];
        for (int i = 0; i < reverseArray.length; i++) {
            reverseArray[i] = arr[arr.length - 1 - i];
        }
        System.arraycopy(reverseArray, 0, arr, 0, reverseArray.length);
    }

    public static void printArray(int[] arr) {
        String r = Arrays.stream(arr).
            mapToObj(s -> String.valueOf(s))
            .collect(Collectors.joining(" "));
        System.out.println("[" + r + "]");
    }
    
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int length = sc.nextInt();
            int[] arr = new int[length];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            reverseArray(arr);
            printArray(arr);
        } catch (Exception e) {
        }
    } 
}