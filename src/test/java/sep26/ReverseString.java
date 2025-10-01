package sep26;

public class ReverseString {
    public static void main(String[] args) {

//        String original = "Automation";
//        String reversed = new StringBuilder(original).reverse().toString();
//        System.out.println("reversed: " + reversed);
//
//
//        String original1 = "Automation";
//        String reversed1 = "";
//
//        for (int j = original1.length()-1; j>=0; j--){
//            reversed1 += original1.charAt(j);
//
//        }
//        System.out.println("Reversed: " + reversed1);

        String original = "Humaira";
        String reversed = new StringBuilder(original).reverse().toString();
        System.out.println(reversed);

        String original2 = "Maroof";
        String reversed2 = "";
        for(int k=original2.length()-1; k>=0; k--){
            reversed2+= original2.charAt(k);

        }
        System.out.println(reversed2);

    }
}
