class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] a=new int[10001];
        Stack<Integer> s=new Stack<>();
        for(int i:nums2){
            while(!s.isEmpty() && s.peek()<i){
                a[s.pop()]=i;
            }
            s.push(i);
        }
        while(!s.isEmpty()){
            a[s.pop()]=-1;
        }
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i]=a[nums1[i]];
        }
        return ans;
    }
}