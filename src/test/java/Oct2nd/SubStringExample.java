package Oct2nd;

public class SubStringExample {
    public static void main(String[] args) {
        String sentence = " karate automation framework";
        //extract the word automation using substring

        System.out.println(sentence.trim().substring(7,17));

        //first letter capitalization

        String word = "karate";
        System.out.println(word.substring(0,1).toUpperCase()+
                word.substring(1));

        // Extract the last 3 characters
        String tech = "JavaScript";
        System.out.println(tech.substring(tech.length()-3));


    }
}
