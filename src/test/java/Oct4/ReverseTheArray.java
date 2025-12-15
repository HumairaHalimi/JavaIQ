package Oct4;

import java.util.Arrays;

public class ReverseTheArray {
   // public static void main(String[] args) {

        // int[] array = {1, 2, 3, 4, 5};
        // for (int i=array.length-1; i>0; i--){
        // System.out.print(array[i] );
//        int[] arrayy = {1, 2, 3, 4, 5};
//        for (int i=arrayy.length-1; i>0; i--){
//            System.out.print(arrayy[i] + ", " );
//        }
//        System.out.println(+arrayy[0]);
//
//        //other way
//        int[] array = {1, 2, 3, 4, 5};
//        System.out.println("Original: " + Arrays.toString(array));
//        int start =0;
//        int end = array.length-1;
//        while(start<end) {
//            int temp = array[start];
//            array[start] = array[end];
//            array[end] = temp;
//            start++;
//            end--;
//        }
//            System.out.println("***********************");
//            System.out.println("Reversed"  + Arrays.toString(array));
//

   // }
    //write a method like  that returns the reversed array.
   public static void main(String[] args) {
       int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9};
       System.out.println("Reversed: " + Arrays.toString(reversedArray(num)));
   }

    public static int[] reversedArray(int[] numbers) {
        int[] reversed = new int[numbers.length];

        for (int i = numbers.length - 1, j = 0; i >= 0; i--, j++) {
            reversed[j] = numbers[i];
        }

        return reversed;
    }


}
