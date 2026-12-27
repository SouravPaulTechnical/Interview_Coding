import java.util.ArrayList;
import java.util.List;

public class Problem29 {
    // Builds one output entry for each integer from 1 through inputNumber.
    public static List<String> fizzBuzz(int inputNumber){
        List<String> calculateString = new ArrayList<>();
        for (int i=1;i<=inputNumber;i++){
            // Test divisibility by both numbers first so the combined case is not shadowed.
            if (i%5==0 && i%3==0){
                calculateString.add("FizzBuzz");
            } else if (i%5==0) {
                calculateString.add("Buzz");
            } else if (i%3==0) {
                calculateString.add("Fizz");
            }
            else {
                calculateString.add(String.valueOf(i));
            }
        }
        return calculateString;
    }
    public static void main(String[] args) {
        // Print the generated sequence for the first fifteen positive integers.
        int inputNumber=15;
        List<String> resultList = new ArrayList<>();
        resultList=fizzBuzz(inputNumber);
        System.out.println(resultList);
    }
}
