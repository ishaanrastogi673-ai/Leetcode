class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb =new StringBuilder();
        int l=words.length;
        for(int i=0;i<l;i++){
            sb.append(words[i]);
            if(s.equals(sb.toString())) return true;
        }
        return false;
    }
}