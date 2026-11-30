class Solution {
    public int mySqrt(int x) {
        int min=1;
        int max=x/2;
        int s=1;
        if(x<2){
            return x;
        }
        while(min<=max){
            int mid=min+(max-min)/2;
            
            if(mid<=x/mid){
                s=mid;
                min=mid+1;
            
            }
            else{
                max=mid-1;
            }
        }
        return s;
    }
}