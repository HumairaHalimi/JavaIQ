package sep27;

public class LargestNumber {
    public static void main(String[] args) {
        int[] numbers= {10,12,40,25,4};
        int max= numbers[0];
        for (int i=1; i<numbers.length; i++){
            if(numbers[i]>max){
                max=numbers[i];
                //System.out.println("new:  " +  max);
            }

        }

        System.out.println("max:  " +  max);
        }
    }

