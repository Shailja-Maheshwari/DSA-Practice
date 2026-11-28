class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] a=new int[nums.length];
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<nums.length;i++){
            a[i]=-1;
        }
        for(int i=0;i<2*nums.length;i++){
            int c=nums[i%nums.length];
            while(!s.isEmpty()&& nums[s.peek()]<c){
                
                a[s.pop()]=c;
            }
            if(i<nums.length) s.push(i);
        }
        return a;
    }
}