bool canPlaceFlowers(int* flowerbed, int flowerbedSize, int n)
{
    int i = 0, c = 0;
    while(i < flowerbedSize)
    {
        if(flowerbed[i] == 0 &&
           (i == 0 || flowerbed[i-1] == 0) &&
           (i == flowerbedSize-1 || flowerbed[i+1] == 0))
        {
            c++;
            i += 2;
        }
        else
            i++;
    }
    return c >= n;
}