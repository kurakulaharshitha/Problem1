class Solution {
    public int[] replaceElements(int[] arr) {
        int largest=-1;
        int curr=0;
        for(int i=arr.length-1;i>=0;i--)
        {
            curr=arr[i];
            arr[i]=largest;
            largest=Math.max(curr,largest);
            
        }
        return arr;
        
    }
}