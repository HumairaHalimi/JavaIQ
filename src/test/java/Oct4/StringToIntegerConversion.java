package Oct4;

public class StringToIntegerConversion {
    public static void main(String[] args) {
        //string to number
        String str  = "1234";
        int number = Integer.parseInt(str);
        int number2= Integer.valueOf(str);
        System.out.println(number2);
        System.out.println("*************************");
        //number to string
        int num = 123;
        String str1= Integer.toString(num);
        String str2 = "" + num;
        //now we can apply string methods on it
        char ch= str2.charAt(0);
        System.out.println(ch);


        System.out.println(str2);


    }
}
