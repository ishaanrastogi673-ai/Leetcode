class Solution {
    public int pivotIndex(int[] nums) {
        int l=nums.length;
        int tsum=0;
        for(int i=0;i<l;i++){
            tsum+=nums[i];
        }
        for(int i=0;i<l;i++){
            int sum1=SUM(nums,0,i-1);
            int sum2=tsum-sum1-nums[i];
            if(sum1==sum2) return i;
        }
        return -1;
    }
    public int SUM(int[] arr,int strt,int end){
        if(end<strt) return 0;
        int sum=0;
        for(int i=strt;i<=end;i++){
            sum+=arr[i];
        }
        return sum;
    }
}