public class SubstringsofSizeThreewithDistinctCharacters_1876 {

    static public int countGoodSubstrings(String s) {

        char[] n = s.toCharArray();

        if (s.length() < 3) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < s.length() - 2; i++) {
            if (n[i] != n[i + 1] && n[i] != n[i + 2] && n[i + 1] != n[i + 2]) {
                count++;
            }
        }

        return count;

    }

    public static void main(String[] args) {
        String s = "xyzzaz";

        System.out.println(countGoodSubstrings(s));

    }
}
