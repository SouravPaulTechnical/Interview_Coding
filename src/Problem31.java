public class Problem31 {
    // Parses each decimal string into a long and returns their numeric sum as text.
    // The arithmetic uses long values, so inputs whose values exceed the long range can overflow.
    public static String addStrings(String s1, String s2){
        long sum1=0;
        long sum2=0;
        int i=0;
        int k=0;
        // Build the first value one decimal digit at a time, multiplying by ten after its first digit.
        for (char c1:s1.toCharArray()){
            sum1= (long) (sum1*Math.pow(10,i)+c1-'0');
            i=1;
        }
        // Apply the same digit accumulation to the second input.
        for (char c2:s2.toCharArray()){
            sum2= (long) (sum2*Math.pow(10,k)+c2-'0');
            k=1;
        }
        return new String(String.valueOf(sum1+sum2));
    }
    public static void main(String[] args) {
        // Print the sum of two sample decimal strings.
        String s1="6913259244";
        String s2="71103343";
        System.out.println(addStrings(s1, s2));
    }
}
