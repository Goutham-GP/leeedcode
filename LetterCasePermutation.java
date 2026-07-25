import java.util.*;

public class LetterCasePermutation {

    public static void backtrack(char[] ch, int index, List<String> result) {

        if (index == ch.length) {
            result.add(new String(ch));
            return;
        }

        if (Character.isLetter(ch[index])) {

            ch[index] = Character.toLowerCase(ch[index]);
            backtrack(ch, index + 1, result);

            ch[index] = Character.toUpperCase(ch[index]);
            backtrack(ch, index + 1, result);

        } else {
            backtrack(ch, index + 1, result);
        }
    }

    public static List<String> letterCasePermutation(String s) {

        List<String> result = new ArrayList<>();
        backtrack(s.toCharArray(), 0, result);
        return result;
    }

    public static void main(String[] args) {

        String s = "a1b2";

        List<String> ans = letterCasePermutation(s);

        System.out.println(ans);
    }
}