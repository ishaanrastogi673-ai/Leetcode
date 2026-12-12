class Solution {
    public int minOperations(int n) {
        int[] ans=new int[n];
        int x=1;
        for(int i=0;i<n;i++){
            ans[i]=x;
            x+=2;
        }
        int sum=(ans[0]+ans[n-1])/2;
        int diff=0;
        for(int i=0;i<n/2;i++){
            diff+=(sum-ans[i]);
        }
        return diff;
    }
}