package Oct2nd;

import java.util.ArrayList;
import java.util.List;

public class EvenAndOddNumbers {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        List<Integer> evenNum= new ArrayList<>();
        List<Integer> oddNum = new ArrayList<>();
        for(int a:numbers){
            if(a%2==0)
                evenNum.add(a);
            else
                oddNum.add(a);
        }

        System.out.println("evenNum:  " + evenNum +" and "
                +"oddNum :" + oddNum);
    }
}
