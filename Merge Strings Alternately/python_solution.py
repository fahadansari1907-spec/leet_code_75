class Solution(object):
    def mergeAlternately(self, word1, word2):
        self.word1=word1
        self.word2=word2
        s1,s2=len(word1),len(word2)
        n,m=0,0
        s=""
        while(n<s1 and m<s2):
            s=s+word1[n]
            n=n+1
            s=s+word2[m]
            m=m+1
        while(n<s1):
            s=s+word1[n]
            n=n+1
        while(m<s2):
            s=s+word2[m]
            m=m+1
        return s

        