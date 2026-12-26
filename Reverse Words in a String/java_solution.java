class Solution {
    public String reverseWords(String s) {
        int len = s.length();
        int l = 0, r = len - 1, st = 0, end = 0;
        char[] temp = new char[len];
        while (r >= 0) {
            while (r >= 0 && s.charAt(r) == ' ')
                r--;
            if (r < 0)
                break;
            st = r;
            while (r >= 0 && s.charAt(r) != ' ')
                r--;
            end = r;
            r++;
            if (l > 0)
                temp[l++] = ' ';
            while (r <= st)
                temp[l++] = s.charAt(r++);
            r = end;
        }
        return new String(temp, 0, l);
    }
}