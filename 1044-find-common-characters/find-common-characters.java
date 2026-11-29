
import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {
        List<String> ans = new ArrayList<>();
        int a[] = new int[26];

        Arrays.fill(a, 1000);

        for (String w : words) {
            int b[] = new int[26];

            for (char c : w.toCharArray())
                b[c - 'a']++;

            for (int i = 0; i < 26; i++)
                a[i] = Math.min(a[i], b[i]);
        }

        for (int i = 0; i < 26; i++)
            while (a[i]-- > 0)
                ans.add("" + (char)(i + 'a'));

        return ans;
    }
}
