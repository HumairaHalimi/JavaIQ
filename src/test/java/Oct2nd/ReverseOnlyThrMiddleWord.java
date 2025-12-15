package Oct2nd;

public class ReverseOnlyThrMiddleWord {
    public static void main(String[] args) {
        //MY CODE
//        String sentence = "karate automation framework";
//        String [] sentence2= sentence.split("automation");
//        for (String str: sentence2){
//            StringBuilder revMidWord = new StringBuilder(sentence.trim().substring(7,17));
//            System.out.println("*********************************");
//            System.out.println(sentence2[0] + revMidWord.reverse() + sentence2[1]);
//        }
        // in general to avoid hard coding do as below:
        String sentence = "Karate automation new framework testing";
        String[] words = sentence.split(" ");
        int middleIndex = words.length / 2;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i == middleIndex) {
                result.append(new StringBuilder(words[i]).reverse());
            } else {
                result.append(words[i]);
            }
            result.append(" ");
        }
        System.out.println(result.toString().trim());


    }
}
