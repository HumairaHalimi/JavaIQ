package Oct1st;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateFromArray {
   // public static void main(String[] args) {
//        Integer[] numbers={1,2,3,4,5,6,1,2,6};
//        //create a set and convert array to a list
//        HashSet<Integer> uniqueNumbers= new HashSet<>(Arrays.asList(numbers));
//        //convert back to array in 2 ways
//        //Integer[] unique = uniqueNumbers.toArray(new Integer[0]);
//        Integer[] unique = uniqueNumbers.toArray(new Integer[uniqueNumbers.size()]);
//        System.out.println(Arrays.toString(numbers));
//        System.out.println(Arrays.toString(unique));
        //(*************************************)
//   public static void main(String[] args) {
//        int[] num={1,2,3,1,2,4,5};
//        //create a hashset
//       HashSet<Integer> temp = new HashSet<>();
//
//        for(int i = 0; i < num.length; ++i)
//            if (!temp.add(num[i])) {
//                System.out.println("duplicate found on index" + i + "with value" + num[i]);
//            }
//        }
        //(************************************)
    //answer with defining a function
   public static void main(String[] args) {
     String[] data= {"a", "b", "c", "a"} ;
     printDuplicate(data);
   }
   public static void printDuplicate( String[] data){
       Set<String> Unique= new HashSet<>();
       for(int i=0; i<data.length; i++){
           if(!Unique.add(data[i])){
               System.out.println(i +" ->  " +data[i]);

           }
       }
   }

}
