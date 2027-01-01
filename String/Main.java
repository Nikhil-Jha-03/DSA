import java.util.HashMap;
import java.util.Map;

public class Main {
    static public int numDifferentIntegers(String word) {

        Map<Integer, Integer> mp = new HashMap<>();




        for (int i = 0; i < word.length(); i++) {
            System.out.println(Integer.parseInt(word));
            System.out.println();
        }

        return 0;
    }

    public static void main(String[] args) {
        String word = "a123bc34d8ef34";

        System.out.println(numDifferentIntegers(word));
    }
}
