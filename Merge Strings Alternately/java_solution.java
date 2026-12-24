class Solution {
    public String mergeAlternately(String word1, String word2) 
    {
       int s1=word1.length(),s2=word2.length(),n=0,m=0,k=0;
       StringBuilder merged=new StringBuilder();
       while(n<s1&&m<s2) 
       {
            merged.append(word1.charAt(n++));
            merged.append(word2.charAt(m++));
        }
        while(n<s1) merged.append(word1.charAt(n++));
        while(m<s2) merged.append(word2.charAt(m++));
        return merged.toString();
    }
}