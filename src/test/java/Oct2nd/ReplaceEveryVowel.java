package Oct2nd;

public class ReplaceEveryVowel {
    public static void main(String[] args) {
        //Replace every vowel in a string using subString with a symbol "*"

        String input = "Java is fun";
        String vowels = "aeiouAEIOU";
        StringBuilder result = new StringBuilder(input);
        for (int i = 0; i < result.length(); i++) {
            String ch = result.substring(i, i + 1);
            if (vowels.contains(ch)) {

                result.replace(i, i + 1, "*");
            }
        }
        System.out.println(result);
        // easy way
        System.out.println("*****************************");
        input = input.replaceAll("[aeiouAEIOU]", "*");
        System.out.println(input);

    }
}

