class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean on[]=new boolean[101];
        for(int i=0;i<bulbs.size();i++)
        {
            int bulb=bulbs.get(i);
            on[bulb]=!on[bulb];
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<=100;i++)
        {if(on[i])
        {
            res.add(i);
        }
        }
        return res;
        
    }
}