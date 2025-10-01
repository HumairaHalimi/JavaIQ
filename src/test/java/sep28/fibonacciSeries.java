package sep28;

import java.util.ArrayList;
import java.util.List;

public class fibonacciSeries {

public static void main(String[] args) {
    System.out.println(createFib(20));
}
public static List<Integer> createFib( int count){
    List<Integer> fibNum= new ArrayList<>();
    if(count <=0) return fibNum;
    fibNum.add(0);
    if(count==1) return fibNum;
    fibNum.add(1);
    for(int i=2; i<count; i++){
    int next = fibNum.get((fibNum.size())-1)+fibNum.get(fibNum.size()-2);
    fibNum.add(next);
    }
    return fibNum;


}
//public static void main(String[] args) {
//    System.out.println(fibNumbers(50)); // Prints first 50 Fibonacci numbers
//}
//
//    public static List<Integer> fibNumbers(int count) {
//        List<Integer> fibNum = new ArrayList<>();
//
//        if (count <= 0) return fibNum;
//
//        fibNum.add(0);
//        if (count == 1) return fibNum;
//
//        fibNum.add(1);
//        for (int i = 2; i < count; i++) {
//            int next = fibNum.get(fibNum.size() - 1) + fibNum.get(fibNum.size() - 2);
//            fibNum.add(next);
//        }
//
//        return fibNum;
//    }

}



