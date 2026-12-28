import java.util.HashMap;
import java.util.Map;

public class Main {
    // Wrong
    static public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> mp = new HashMap<>();

        for (Character iterable_element : s1.toCharArray()) {
            mp.put(iterable_element, 1);
        }
        System.out.println(mp);

        for (int i = 0; i < s2.length()-s1.length()+1; i++) {

            int isIt = 0;
            for (int j = 0; j < s1.length(); j++) {

                if (mp.containsKey(s2.charAt(i + j))) {
                    System.out.println(s2.charAt(i + j));
                    isIt += 1;
                }

            }
            if (isIt == s1.length()) {
                System.out.println(isIt);
                System.out.println(s1.length());
                return true;
            }
        }

        return false;

    }

    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "ooolleoooleh";

        System.out.println(checkInclusion(s1, s2));
    }
}
