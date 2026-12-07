class Solution {
    public int maxLevelSum(TreeNode root) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int level=height(root)+1;
        for(int i=1;i<=level;i++){
            map.put(i,SUM(root,i));
        }
        int maxl=-1;int maxsum=Integer.MIN_VALUE;;
        for(int i:map.keySet()){
            if(map.get(i)>maxsum){
                maxsum=map.get(i);
                maxl=i;
            }
        }
        return maxl;
    }
    public int height(TreeNode root){
        if(root==null) return 0;
        if(root.right==null && root.left==null) return 0;
        return 1+ Math.max(height(root.left) ,height(root.right));
    }
    public int SUM(TreeNode root,int n){
        ArrayList<Integer> list=new ArrayList<>();
        if(root==null) return 0;
        if(n==1) return root.val;
        return SUM(root.left,n-1) + SUM(root.right,n-1);
    }
}