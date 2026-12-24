class Solution(object):
    def gcdOfStrings(self, str1, str2):
        self.str1=str1
        self.str2=str2
        s1,s2=len(str1),len(str2)
        def gcd(a,b):
            while(b):
                t=a%b
                a=b
                b=t
            return a
        g=gcd(s1,s2)
        if str2+str1==str1+str2:
            return str1[:g]
        else:
            return ""
        