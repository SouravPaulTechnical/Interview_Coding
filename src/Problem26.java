public class Problem26 {
    // Compares each position against the first string and stops at the first mismatch.
    // The accumulated characters are therefore the common prefix shared by all strings.
    public static String longestCommonPrefix(String[] strs){
        StringBuilder stringBuilder = new StringBuilder();
        for(int i=0;i<strs[0].length();i++){
            boolean isMatching=true;

            // This guard is reached only after strs[0] has already been accessed above.
            if(strs == null || strs.length==0){
                return "";
            }

            // Check the character at this position in every remaining string.
            for(int j=1;j<strs.length;j++){
                if(i>=strs[j].length()){
                    isMatching=false;
                    break;
                }
                if(strs[0].charAt(i)!=strs[j].charAt(i)){
                    isMatching=false;
                    break;
                }
            }
            if(isMatching){
                stringBuilder.append(strs[0].charAt(i));
            }
            else{
                break;
            }
        }
        return stringBuilder.toString();
    }
    public static void main(String[] args) {
        // Demonstrate that the shorter input limits the common prefix.
        String[] strs=new String[]{"ab","a"};
        System.out.println(longestCommonPrefix(strs));
    }
}
