class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer,Integer> m=new HashMap<>();
       for(int i:nums){
        m.put(i,m.getOrDefault(i,0)+1);
       }
       ArrayList<Integer> a=new ArrayList<>();
       for(int i:m.keySet()){
        if(m.get(i)==2) a.add(i);
       }
       return a;
    }
}