public class LengthOfLastWord_58 {

    static public int lengthOfLastWord(String s) {

        int n = s.length() - 1;

        while (s.charAt(n) == ' ') {
            n--;
        }

        int ans = 0;

        while (n >= 0 && s.charAt(n) != ' ') {
            n--;
            ans++;
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "Hello World";
        System.out.println(lengthOfLastWord(s));
    }
}
