class Solution {
    public int pivotIndex(int[] nums) {
        int l=nums.length;
        int tsum=0;
        for(int i=0;i<l;i++){
            tsum+=nums[i];
        }
        int sum1=0;
        for(int i=0;i<l;i++){
            int sum2=tsum-sum1-nums[i];
            if(sum1==sum2) return i;
            sum1+=nums[i];
        }
        return -1;
    }
}