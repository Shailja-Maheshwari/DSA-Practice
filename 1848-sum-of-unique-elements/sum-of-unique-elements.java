class Solution {
    public int sumOfUnique(int[] nums) {
        int[] f=new int[101];
        for(int i:nums){
            f[i]++;
        }
        int s=0;
        for(int i=1;i<=100;i++){
            if(f[i]==1) s+=i;
        }
        return s;
    }
}