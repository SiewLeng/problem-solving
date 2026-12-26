package utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Utility {

    public static void printStringArr(String[] arr) {
        System.out.println(Arrays.stream(arr).collect(Collectors.joining(" ")));
    }

    public static void printIntArray(int[] arr) {
        String r = Arrays.stream(arr).
            mapToObj(s -> String.valueOf(s))
            .collect(Collectors.joining(" "));
        System.out.println(r);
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