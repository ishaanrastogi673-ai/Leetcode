class Solution {
    public int pivotIndex(int[] nums) {
        int l=nums.length;
        for(int i=0;i<l;i++){
            int sum1=SUM(nums,0,i-1);
            int sum2=SUM(nums,i+1,l-1);
            if(sum1==sum2) return i;
        }
        return -1;
    }
    public int SUM(int[] arr,int strt,int end){
        if(end<strt) return 0;
        if(strt== arr.length) return 0;
        int sum=0;
        for(int i=strt;i<=end;i++){
            sum+=arr[i];
        }
        return sum;
    }
}