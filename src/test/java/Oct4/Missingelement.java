package Oct4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Missingelement {
    public static void main(String[] args) {
        int[] array = {1, 2, 4, 6, 7}; // Missing: 3, 5
        List<Integer> missing = findMissingNumbers(array);
        int[] array1 = {1, 2, 4, 6, 7}; // Missing: 3, 5
        List<Integer> missing1 = findMissingNumbers1(array1);

        System.out.println("Missing numbers: " + missing);
    }

    public static List<Integer> findMissingNumbers(int[] array) {
        int max = 0;
        // Step 1: Find the maximum value in the array
        for (int num : array) {
            if (num > max) {
                max = num;
            }
        }
        // Step 2: Create a boolean array to mark presence
        boolean[] present = new boolean[max + 1];
        for (int num : array) {
            present[num] = true;
        }
        // Step 3: Collect missing numbers
        List<Integer> missingList = new ArrayList<>();
        for (int i = 1; i <= max; i++) {
            if (!present[i]) {
                missingList.add(i);
            }
        }
        return missingList;
    }


//this approach is good but what if array is empty and Max remains 0 or what if
// array starts from a number other than 1

// Below is the enhanced version of the code:

    public static List<Integer> findMissingNumbers1(int[] array1) {
        if (array1.length == 0) return Collections.emptyList();

        int min = array1[0];
        int max = array1[0];

        //find min and max
        for (int num : array1) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        boolean[] present = new boolean[max + 1];
        for (int num : array1) {
            present[num] = true;
        }
        List<Integer> missingList = new ArrayList<>();
        for (int i = min; i <= max; i++) {
            if (!present[i]) {
                missingList.add(i);
            }
        }
        return missingList;
    }


}