class Solution {
    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
    public String gcdOfStrings(String str1, String str2) {
        int s1 = str1.length(), s2 = str2.length();
        for (int i = 0; i < s1 + s2; i++) {
            char c1 = i < s1 ? str1.charAt(i) : str2.charAt(i - s1);
            char c2 = i < s2 ? str2.charAt(i) : str1.charAt(i - s2);
            if (c1 != c2) {
                return "";              
            }
        }
        return str1.substring(0, gcd(s1, s2));
    }
}