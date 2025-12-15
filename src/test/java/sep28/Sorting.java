package sep28;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sorting {
    public static void main(String[] args) {
        Integer[] num = {5, 2, 9, 1};
        List<Integer> numbers = Arrays.asList(num);
        Collections.sort(numbers);  // Ascending
        Collections.sort(numbers, Collections.reverseOrder());

        System.out.println(numbers);  // [1, 2, 5, 9]

    }
}
