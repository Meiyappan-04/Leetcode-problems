class Solution {
    public int largestAltitude(int[] gain) {
        int[] ans = new int[gain.length+1];
        ans[0]=0;
        int Max = 0;
        for(int i = 0;i<gain.length;i++){
            ans[i+1]=gain[i]+ans[i];
            Max= Math.max(Max,ans[i]);
        }
        Max = Math.max(Max,ans[gain.length]);
        return Max;
    }
}