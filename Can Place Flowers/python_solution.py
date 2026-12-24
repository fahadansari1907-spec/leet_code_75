class Solution(object):
    def canPlaceFlowers(self, flowerbed, n):
        self.flowerbed=flowerbed
        self.n=n
        i,c=0,0
        while i<len(flowerbed):
            if (flowerbed[i]==0 and (i==0 or flowerbed[i-1]==0)and (i==len(flowerbed)-1 or flowerbed[i+1]==0)):
                c+=1
                i+=2
            else:
                i+=1
        return c>=n
        