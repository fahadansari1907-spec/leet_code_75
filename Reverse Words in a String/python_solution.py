class Solution(object):
    def reverseWords(self, s):
        self.s=s
        temp=[]
        l,r,st,end=0,len(s)-1,0,0
        while(r>=0):
            while(r>=0 and s[r]==' '):
                r-=1
            if r<0:
                break
            st=r
            while(r>=0 and s[r]!=' '):
                r-=1
            end=r
            r+=1
            if(l>0):
                temp.append(' ')
            while(st>=r):
                temp.append(s[r])
                r+=1
                l+=1
            r=end
        return ''.join(temp)