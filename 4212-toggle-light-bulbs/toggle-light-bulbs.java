class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] b = new int[101];
        for(int bulb : bulbs){
            b[bulb]^=1;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<101; i++){
            System.out.println(i + " : " + b[i]);
            if(b[i]==1)
                ans.add(i);
        }
        return ans;
    }
}