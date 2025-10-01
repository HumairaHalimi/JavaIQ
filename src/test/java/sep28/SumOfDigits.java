package sep28;

public class SumOfDigits {
    public static void main(String[] args) {
        int number= 12366;
        int sum =0;

        while (number>0){
            sum+=number%10;
            number/=10;

        }
        System.out.println(sum);
    }
}
