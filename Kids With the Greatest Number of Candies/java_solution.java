class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) 
    {
        int max=candies[0];
        for(int i=1;i<candies.length;i++)
        {
            max=max>candies[i]?max:candies[i];
        }   
        List<Boolean> res=new ArrayList<>();
        for(int i=0;i<candies.length;i++)
        {
            res.add(extraCandies+candies[i]>=max?true:false);
        } 
        return res;
    }
}