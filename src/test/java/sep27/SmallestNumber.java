package sep27;

public class SmallestNumber {
    public static void main(String[] args) {
        int [] num = {1,2,3,6,8,10};
        int min = num[0];
        for (int i=1; i<num.length; i++){
            if ( num[i] < min){
                min = num[i];

            }
        }
        System.out.println("min :  " +min);
    }
}
