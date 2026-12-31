class Solution {
    public int findCenter(int[][] edges) {
        // HashMap<Integer,Integer> map=new HashMap<>();
        // int m=edges.length;
        // int n=edges[0].length;
        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         int nn=edges[i][j];
        //         if(!map.containsKey(nn)) map.put(nn,1);
        //         else map.put(nn,map.get(nn)+1);
        //     }
        // }
        // int max=Integer.MIN_VALUE;
        // int num=-1;
        // for(int i:map.keySet()){
        //     int l=map.get(i);
        //     if(l>max){
        //         max=l;
        //         num=i;
        //     }
        // }
        // return num;
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]) return edges[0][0];
        else return edges[0][1];

    }
}