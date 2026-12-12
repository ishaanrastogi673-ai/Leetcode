class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int sum=0;
        int l=arr.length;
        for(int i=0;i<l;i++){
            int count=0;
            int temp=0;
            for(int j=i;j<l;j++){
                temp+=arr[j];
                count++;
                if(count%2!=0) sum+=temp;
            }
        }
        return sum;
    }
}