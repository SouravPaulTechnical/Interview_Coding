import java.util.*;

public class Problem32 {
    public static boolean buddyStrings(String s, String goal){
// A single swap cannot change the string length.
        if (s.length()!=goal.length()){
            return false;
        }
// For two characters, swapping the pair is equivalent to reversing the string.
        if (s.length()==2){
            return new StringBuilder(s).reverse().toString().equals(goal);
        }
// Equal strings can match after one swap only when two positions hold the same character.
        if (s.equals(goal)){
            Map<Character, Integer> checkFrequency=new LinkedHashMap<>();
            for (char c:s.toCharArray()){
                checkFrequency.put(c, checkFrequency.getOrDefault(c, 0)+1);
            }
            for (Map.Entry<Character,Integer> resultMap : checkFrequency.entrySet()){
                if (resultMap.getValue()>1){
                    return true;
                }
            }
            return false;
        }
// For unequal strings, record corresponding characters and collect every position that differs.
        Map<Integer, Character> storeCharacterIndexForGoal = new LinkedHashMap<>();
        int counter=0;
        for (char c:goal.toCharArray()){
            storeCharacterIndexForGoal.put(counter, c);
            counter++;
        }
        Map<Integer, Character> storeCharacterIndexForS = new LinkedHashMap<>();
        int counter2=0;
        for (char c:s.toCharArray()){
            storeCharacterIndexForS.put(counter2, c);
            counter2++;
        }
        List<Integer> storeMismatchedIndex = new ArrayList<>();
        for (Map.Entry<Integer, Character> checkMismatachedValue : storeCharacterIndexForS.entrySet()){
            Integer key=checkMismatachedValue.getKey();
            Character value = checkMismatachedValue.getValue();
            Character valueForGoal = storeCharacterIndexForGoal.get(key);
            if (value!=valueForGoal){
                storeMismatchedIndex.add(key);
            }
        }
        if (storeMismatchedIndex.size()!=2){
            return false;
        }
        // Swap the two mismatching characters in a copy and compare it with the target string.
        char[] sCharArray=s.toCharArray();
        char temp=sCharArray[storeMismatchedIndex.get(1)];
        sCharArray[storeMismatchedIndex.get(1)]=sCharArray[storeMismatchedIndex.get(0)];
        sCharArray[storeMismatchedIndex.get(0)]=temp;
        StringBuilder stringBuilder=new StringBuilder();
        for (char c:sCharArray){
            stringBuilder.append(c);
        }
        return stringBuilder.toString().equals(goal);
    }
    public static void main(String[] args) {
        // Demonstrate the equal-string case; it succeeds only when a repeated character exists.
        String s="abcd";
        String goal="abcd";
        System.out.println(buddyStrings(s, goal));
    }
}
