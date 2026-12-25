class Solution(object):
    def reverseVowels(self, s):
        self.s=s
        sl=list(s)
        l,r=0,len(s)-1
        while(l<=r):
            if sl[l] in "AEIOUaeiou":
                while((r>=0) and (sl[r] not in "AEIOUaeiou")):
                    r-=1
                temp=sl[l]
                sl[l]=sl[r]
                sl[r]=temp
                r-=1
            l+=1
        return ''.join(sl)