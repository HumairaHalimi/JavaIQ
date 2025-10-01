package sep27;

public class PalindromeCheck {
    static String str = "Madam";
    public static void main(String[] args) {
        System.out.println(isPalendrome(str));
    }
    public static boolean isPalendrome(String str) {
        str = str.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(str);
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}


