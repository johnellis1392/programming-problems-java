package jellis.leetcode;

import java.util.ArrayDeque;

public class RegexpMatching {
    public record T(String in, String p, Boolean exp) {
    }

    public boolean isMatch(final String s, final String p) {
        var sq = new ArrayDeque<Character>();
        var pq = new ArrayDeque<Character>();
        for (var c : s.toCharArray()) sq.add(c);
        for (var c : p.toCharArray()) pq.add(c);

        while (!sq.isEmpty() && !pq.isEmpty()) {
            char sc = sq.remove(), pc = pq.remove();
            if (!pq.isEmpty() && pq.peek() == '*') {
                pq.remove();
                if (pc == '.') {
                    while (!sq.isEmpty() && sq.peek() != pq.peek()) sq.remove();
                } else if (sc != pc) {
                    continue;
                } else {
                    while (!sq.isEmpty() && sq.peek() == pc) sq.remove();
                }
            } else if (pc == '.') {
                continue;
            } else if (sc != pc) {
                return false;
            } else {
                continue;
            }
        }

        return sq.isEmpty() && pq.isEmpty();
    }

    public static void main(String[] args) {
        var main = new RegexpMatching();
        var tests = new T[]{
            new T("aa", "a", false),
            new T("aa", "a*", true),
            new T("ab", ".*", true),
            new T("mississippi", "mis*is*p*.", false),
            new T("ab", ".*c", false),
            new T("aaa", "a*a", true)
        };
        for (var test : tests) {
            var actual = main.isMatch(test.in, test.p);
            if (actual != test.exp) {
                System.out.printf("FAILURE: %s, actual=%s\n", test, actual);
            } else {
                System.out.println("SUCCESS: " + test);
            }
        }
    }
}
