package utility;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Utility {

    public static void printStringArr(String[] arr, BufferedWriter bw) throws IOException {
        String s = Arrays.stream(arr).collect(Collectors.joining(" "));
        bw.write(s);
    }

    public static void printIntArray(int[] arr, BufferedWriter bw) throws IOException {
        String s = Arrays.stream(arr)
            .mapToObj(i -> String.valueOf(i))
            .collect(Collectors.joining(" "));
        bw.write(s);
    }

    public static void printIntArrayList(List<Integer> arr, BufferedWriter bw) throws IOException {
        String result = arr.stream()
            .map(i -> String.valueOf(i))
            .collect(Collectors.joining(" "));
        bw.write(result);
    }

    public static String convertLineToWord(String s) {
        return s.trim();
    }

    public static int convertLineToInt(String s) {
        return Integer.parseInt(s.trim());
    }

    public static int[] convertLineToIntArray(String s) {
        int[] arr = Arrays.stream(s.trim().split(" "))
            .map(i -> Integer.valueOf(i))
            .mapToInt(n -> n)
            .toArray();
        return arr;
    }

    public static ArrayList<Integer> convertLineToIntArrayList(String s) {
        ArrayList<Integer> arr = 
        Arrays.stream(s.trim().split(" "))
            .map(i -> Integer.valueOf(i))
            .collect(Collectors.toCollection(() -> new ArrayList<>()));
        return arr;
    }
    
}