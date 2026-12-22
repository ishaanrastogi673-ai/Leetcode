class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        int l=s.length();
        for(int i=0;i<l;i++){
            char ch=s.charAt(i);
            if(!map.containsKey(ch)) map.put(ch,1);
            else map.put(ch,map.get(ch)+1);
        }
        int si=map.size();
        if(k>si) return 0;
        int diff=si-k;
        int sum=0;
        while(diff!=0){
            int small=Integer.MAX_VALUE;
            char cc='a';
            for(char ch:map.keySet()){
                if(map.get(ch)<small) {small=map.get(ch);cc=ch;}
            }
            map.remove(cc);
            sum+=small;
            diff--;
        }
        return sum;
    }
}