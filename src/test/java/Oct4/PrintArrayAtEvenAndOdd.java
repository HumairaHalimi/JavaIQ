package Oct4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrintArrayAtEvenAndOdd {
    //public static void main(String[] args) {
//        String[] elements = {"Java", "Selenium", "TestNG", "Maven", "Jenkins", "Docker"};
////        List<String> even = new ArrayList<>();
////        List<String> odd = new ArrayList<>();
//        for( int i=0; i<elements.length; i+=2){
//            System.out.println("elements at evenIndexes: " + elements[i]);
//            }
//        for (int i = 1; i < elements.length; i+=2) {
//            System.out.println("elements at oddIndexes: " + elements[i]);
//        }

     //   }
     public static void main(String[] args) {
         String[] elements = {"Java", "Selenium", "TestNG", "Maven", "Jenkins", "Docker"};
         System.out.println(oddAndEvenElements( elements));
     }
        public static  Map<String, List<String>>  oddAndEvenElements(String[] strings ){
            String[] elements = {"Java", "Selenium", "TestNG", "Maven", "Jenkins", "Docker"};
            List<String> evenIndexedElements = new ArrayList<>();
            List<String> oddIndexedElements= new ArrayList<>();

            for(int i=0; i<elements.length; i++){
                if(i%2==0){
                    evenIndexedElements.add(elements[i]);
                }else{
                    oddIndexedElements.add(elements[i]);
                }
            }
            System.out.println("evenIndexedElements: " + evenIndexedElements +
                    "   oddIndexedElements:   "+ oddIndexedElements );
            System.out.println("************************");
            Map<String, List<String>> result = new HashMap<>();
            result.put("even", evenIndexedElements);
            result.put("odd", oddIndexedElements);

       // return evenIndexedElements;
            return result;

        }


    }

