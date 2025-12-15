package Oct2nd;

public class StringLengthWithoutMethod {
    public static void main(String[] args) {
//        String str = "automation";
//        System.out.println(str.length());

        //without use of length

        String str = "automation";
        int length = 0;
        try {
            while (true) {
                str.charAt(length);
                length++;
            }
        } catch (StringIndexOutOfBoundsException e) {

        }
        System.out.println(length);

    }
}
