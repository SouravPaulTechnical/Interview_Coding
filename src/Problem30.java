import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Problem30 {
    // Counts characters in the longer string, subtracts the original string's counts,
    // and returns the character whose remaining count is one.
    public static char findTheDifference(String originalString, String addedString){
        Map<Character, Integer> countExtraFrequency = new HashMap<>();
        // Start with the frequency of every character in the string that has one extra character.
        for (char eachCharacter : addedString.toCharArray()){
            countExtraFrequency.put(eachCharacter, countExtraFrequency.getOrDefault(eachCharacter, 0)+1);
        }
        // Cancel one occurrence for each character present in the original string.
        for (char eachCharacterInOriginalString : originalString.toCharArray()){
            if (countExtraFrequency.containsKey(eachCharacterInOriginalString)){
                countExtraFrequency.put(eachCharacterInOriginalString, countExtraFrequency.get(eachCharacterInOriginalString)-1);
            }
        }
        // Under the expected one-extra-character input contract, the remaining count identifies it.
        for (Map.Entry<Character, Integer> resultMap : countExtraFrequency.entrySet()){
            if (resultMap.getValue()==1){
                return resultMap.getKey();
            }
        }
        throw new IllegalArgumentException("No Extra Character found !");
    }
    public static void main(String[] args) {
        // The sample strings differ by the added character 'e'.
        String originalString="abcd";
        String addedString="adcbe";
        System.out.println(findTheDifference(originalString, addedString));
    }
}
