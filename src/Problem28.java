import java.util.LinkedHashMap;
import java.util.Map;

public class Problem28 {
    // Keeps consonants in place, collects vowels in encounter order, then fills their
    // marked positions with the collected vowels in reverse order.
    public static String reverseVowels(String inputString){
        // The map records vowel positions and characters but is not used later in this method.
        Map<Integer, Character> storeIndexNumber = new LinkedHashMap<>();
        char[] storeString=new char[inputString.length()];
        StringBuilder stringBuilder=new StringBuilder();
        int indexCounter=0;
        for (Character eachChar : inputString.toCharArray()){
            // Mark vowel slots with a newline placeholder so they can be replaced after reversal.
            if (eachChar.equals('a') || eachChar.equals('e') || eachChar.equals('i') || eachChar.equals('o') || eachChar.equals('u') ||
            eachChar.equals('A') || eachChar.equals('E') || eachChar.equals('I') || eachChar.equals('O') || eachChar.equals('U')){
                storeIndexNumber.put(indexCounter, eachChar);
                stringBuilder.append(eachChar);
                storeString[indexCounter]='\n';
                indexCounter++;
            }
            else {
                storeString[indexCounter]=eachChar;
                indexCounter++;
            }
        }
        // Reverse only the collected vowels; the other characters remain in their original slots.
        stringBuilder.reverse();
        int counter=0;
        int counter2=0;
        for (char c:storeString){
            // Replace each placeholder with the next vowel from the reversed sequence.
            if (c=='\n'){
                storeString[counter]=stringBuilder.charAt(counter2);
                counter2++;
            }
            counter++;
        }
        return new String(storeString);
    }
    public static void main(String[] args) {
        // Demonstrate reversing the vowels in a sample word.
        String inputString = "leetcode";
        System.out.println(reverseVowels(inputString));
    }
}
