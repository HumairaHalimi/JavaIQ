package Oct1st;

public class ReverswordsInStringWithBuilder {
    public static void main(String[] args) {
        String sentence =" Java coding is fun";
        String [] words= sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for(String word:words){
            StringBuilder reversedWord = new StringBuilder(word);

            result.append(reversedWord.reverse()).append(" ");
        }
        System.out.println("Original: " + sentence);
        System.out.println("Reversed words: " + result.toString().trim());
// to capitalize first letter of each word
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word).reverse();
            String capitalized = reversedWord.substring(0, 1).toUpperCase() + reversedWord.substring(1);
            result.append(capitalized).append(" ");
        }


    }
}
