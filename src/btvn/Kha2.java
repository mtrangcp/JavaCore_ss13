package btvn;

import java.util.*;

public class Kha2 {
    public static List<String> removeDuplicateAndSort(List<String> medicines) {
        Set<String> uniqueSet = new HashSet<>(medicines);
        List<String> uniqueList = new ArrayList<>(uniqueSet);
        Collections.sort(uniqueList);

        return uniqueList;
    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList(
                "Paracetamol",
                "Ibuprofen",
                "Panadol",
                "Paracetamol",
                "Aspirin",
                "Ibuprofen"
        );

        System.out.println("Input: " + input);
        List<String> result = removeDuplicateAndSort(input);
        System.out.println("Output: " + result);
    }
}
