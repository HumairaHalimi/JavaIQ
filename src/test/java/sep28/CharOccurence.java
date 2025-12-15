package sep28;

import java.util.HashMap;

public class CharOccurence {
    public static void main(String[] args) {
//String str="Automation";
//        HashMap<Character, Integer> charCount = new HashMap<>();
//        for(char ch:str.toCharArray()){
//            if(charCount.containsKey(ch)){
//                charCount.put(ch, charCount.get(ch)+1);
//            } else {
//                charCount.put(ch, 1);
//            }
//
//        }
//        System.out.println(charCount);
        String str = "Afghanistan";
        HashMap<Character, Integer> charCount = new HashMap<>();
        for (char ch : str.toCharArray()) {
            if (charCount.containsKey(ch)) {
                charCount.put(ch, charCount.get(ch) + 1);
            } else {
                charCount.put(ch, 1);
            }
        }
        System.out.println(charCount);
    }

}
