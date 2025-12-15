package Oct10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Missingelement2 {
    public static void main(String[] args) {
        int [] nums= {1,2,3,8};
        System.out.println(missings(nums));
    }
    public static List<Integer> missings(int [] number){
        if (number.length==0) return Collections.emptyList();

        int min= number[0];
        int max = number[0];

        //find min and max

        for( int i:number) {
            if (i < min) min = i;
            if (i >= max) max = i;
        }
        //define a list to check the presence of element
        boolean [] present = new boolean[max+1];
        for(int i:number){
             present[i]=true;
        }
        List<Integer>missingList=new ArrayList<>();
        for(int i =min; i<=max; i++){
            if(!present[i]){
                missingList.add(i);
            }
        }
        return missingList;


    }
}
