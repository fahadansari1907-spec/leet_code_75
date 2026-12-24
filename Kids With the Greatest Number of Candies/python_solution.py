class Solution(object):
    def kidsWithCandies(self, candies, extraCandies):
        self.candies=candies
        self.extraCandies=extraCandies
        Max=max(candies)
        return [True if candies[i]+extraCandies>=Max else False for i in range(len(candies))]
        