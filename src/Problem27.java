import java.util.LinkedHashMap;
import java.util.Map;

public class Problem27 {
    // Counts lowercase English letters, then scans left to right for the first count of one.
    // The fixed-size index calculation assumes every character is between 'a' and 'z'.
    public static int optimize(String s){
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }
    // Map-based version: preserve first-seen character order and remember each character's last index.
    // The first character with frequency one has its original position returned.
    public static int firstUniqChar(String inputString){
        int indexNumber=0;
        Map<Character, Integer> storeIndex = new LinkedHashMap<>();
        Map<Character, Integer> checkFrequency = new LinkedHashMap<>();
        for (Character eachCharacter : inputString.toCharArray()){
            checkFrequency.put(eachCharacter, checkFrequency.getOrDefault(eachCharacter, 0)+1);
            storeIndex.put(eachCharacter, indexNumber);
            indexNumber++;
        }
        for (Map.Entry<Character, Integer> result : checkFrequency.entrySet()){
            if (result.getValue()==1){
                return storeIndex.get(result.getKey());
            }
        }
        return -1;
    }
    public static void main(String[] args) {
//        String inputString = "loveleetcode";
        // Run the array-counting implementation on a sample string.
        String s = "leetcode";

//        System.out.println(firstUniqChar(inputString));
        System.out.println(optimize(s));
    }
}
