class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        int l=bulbs.size();
        for(int i=0;i<l;i++){
            int n=bulbs.get(i);
            if(!map.containsKey(n)) map.put(n,1);
            else map.put(n,map.get(n)+1);
        }
        for(int i:map.keySet()){
            if(map.get(i)%2!=0) list.add(i);
        }
        Collections.sort(list);
        return list;
    }
}