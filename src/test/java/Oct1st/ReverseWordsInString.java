package Oct1st;

public class ReverseWordsInString {
    public static void main(String[] args) {
        String sentence = "Java Interview question";
        String[] words = sentence.split(" ");
        String res = "";

        for (String word : words) {
            char[] ch = word.toCharArray();
            String reversed = "";

            for (int i = ch.length - 1; i >= 0; i--) {
                reversed += ch[i];
            }
            res += reversed + " ";
        }
        System.out.println("original :" + sentence);
        System.out.println(" reversed words :" + res.trim());

    }
}
