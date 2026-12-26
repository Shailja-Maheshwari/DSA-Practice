class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> m=new HashMap<>();
        for(int i:bulbs){
            m.put(i,m.getOrDefault(i,0)+1);
        }
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i:m.keySet()){
            if(m.get(i)%2!=0){
                ans.add(i);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}