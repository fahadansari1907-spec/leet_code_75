bool* kidsWithCandies(int* candies, int candiesSize, int extraCandies, int* returnSize) 
{
    int max=candies[0];
    for(int i=1;i<candiesSize;i++) max=candies[i]<max?max:candies[i];
    bool *res=(bool*)malloc(candiesSize*sizeof(bool));
    for(int i=0;i<candiesSize;i++) res[i]=candies[i]+extraCandies>=max?true:false;
    *returnSize=candiesSize;
    return res;
}