class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max_candies=candies[0];
        List<Boolean> candiest=new ArrayList<>();
        for(int i=0;i<candies.length;i++)
        {
            if(candies[i]>max_candies)
            {
                max_candies=candies[i];
            }
        }

        for(int i=0;i<candies.length;i++)
        {
            int total_candies=candies[i]+extraCandies;
            if(total_candies>=max_candies)
            {
                candiest.add(true);
            }
            else
            {
                candiest.add(false);
            }
        }
        return candiest;
        
    }
}