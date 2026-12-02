
class Solution {
    public String licenseKeyFormatting(String s, int k) {
        s = s.replace("-", "").toUpperCase();

        String ans = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            ans = s.charAt(i) + ans;

            if (i > 0 && (s.length() - i) % k == 0) {
                ans = "-" + ans;
            }
        }

        return ans;
    }
}
