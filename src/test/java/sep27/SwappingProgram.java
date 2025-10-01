package sep27;

public class SwappingProgram {
    public static void main(String[] args) {
        int a = 10;
        int b= 20;
        System.out.println("before the  method applies a= "+ a + ",b=  " + b );

        //using arithmetic operation

        a= a+b; // a= 10+20=30
        b= a-b; // b= 30-20 =10
        a= a-b;

        System.out.println("After  the  method applies a= "+ a + ",b=  " + b );

    }
}
