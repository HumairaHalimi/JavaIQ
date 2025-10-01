package sep28;

public class Factorial {
//    public static void main(String[] args) {
//        int num = 5;
//        System.out.println(calculateFactorial(num));
//    }
//
//    public static int calculateFactorial(int num) {
//        int res = 1;
//
//        for(int i = 1; i <= num; ++i) {
//            res *= i;
//            System.out.println(i);
//        }
//        return res;
//    }
public static void main(String[] args) {
    int num = 5;
    System.out.println(calculateFactorial(num));
}
public static int calculateFactorial(int num){
    int res =1;
    for (int i=1; i<num; i++){
        res *=i;
        System.out.print(i);
        System.out.println( );

    }
    return res;
}
}
