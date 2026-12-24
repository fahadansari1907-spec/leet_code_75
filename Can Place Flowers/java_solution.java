class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) 
    {
        int i=0,c=0;
        while(i<flowerbed.length)
        {
            if(flowerbed[i]==0&&(i==0||flowerbed[i-1]==0)&&(i==flowerbed.length-1||flowerbed[i+1]==0))
            {
                c++;
                i=i+2;
            }
            else
            {
                i++;
            }
        }
        return c>=n;
    }
}