class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        char prev = sb.charAt(0);
        for (int i = 1; i < n; i++) {
            prev = sb.charAt(i - 1);
            if (Character.isDigit(sb.charAt(i))) {
                char curr = (char) (prev + (sb.charAt(i) - '0'));
                sb.setCharAt(i, curr);
            }
        }
        return sb.toString();
    }
}