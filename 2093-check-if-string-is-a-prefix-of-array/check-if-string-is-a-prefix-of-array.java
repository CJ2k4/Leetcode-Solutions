class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int idx = 0;
        String curr = "";
        for(int i = 0;i<n; i++){
            curr+=words[i];
            if(curr.length()>=s.length())break;
        }
        return s.equals(curr);
    }
}